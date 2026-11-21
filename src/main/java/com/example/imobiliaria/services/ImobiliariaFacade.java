package com.example.imobiliaria.services;

import com.example.imobiliaria.exceptions.*;
import com.example.imobiliaria.models.*;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import com.example.imobiliaria.exceptions.PagamentoJaRealizadoException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;

import java.util.Optional;

@Service
public class ImobiliariaFacade {
    final ClienteService clienteService;
    final PagamentoService pagamentoService;
    final ImovelService imovelService;
    final ContratoService contratoService;

    public ImobiliariaFacade(
            ClienteService clienteService,
            PagamentoService pagamentoService,
            ImovelService imovelService,
            ContratoService contratoService) {
        this.clienteService = clienteService;
        this.pagamentoService = pagamentoService;
        this.imovelService = imovelService;
        this.contratoService = contratoService;
    }
    //Cliente
    public ClienteModel clienteSave(ClienteModel clienteModel) {
        return clienteService.save(clienteModel);
    }

    @Transactional
    public void clienteDelete(Long id) {
        var clienteOptional = clienteService.findById(id);
        if (clienteOptional.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Cliente não encontrado.");
        }

        ClienteModel cliente = clienteOptional.get();
        if (!cliente.getImoveis().isEmpty()) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Não é possível excluir um cliente que possui imóveis vinculados.");
        }
        if (!cliente.getContratos().isEmpty()) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Não é possível excluir um cliente que possui contratos como inquilino.");
        }
        clienteService.delete(cliente);
    }

    public Page<ClienteModel> clienteFindAll(Pageable pageable) {
        return clienteService.findAll(pageable);
    }
    public Optional<ClienteModel> clienteFindById(Long id) {
        return clienteService.findById(id);
    }

    //Imovel
    public ImovelModel imovelSave(ImovelModel imovelModel) {
        return imovelService.save(imovelModel);
    }


    @Transactional
    public void imovelDelete(Long id) {
        var imovelOptional = imovelService.findById(id);

        if (imovelOptional.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Imóvel não encontrado.");
        }

        ImovelModel imovel = imovelOptional.get();
        if (imovel.getStatus() == StatusImovelEnum.ALUGADO) {
            throw new ImovelAlugadoException("Não é possível excluir um imóvel que está alugado.");
        }

        if (!imovel.getContratos().isEmpty()) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Não é possível excluir um imóvel que possui contratos vinculados.");
        }
        imovelService.delete(imovel);
    }

    public Page<ImovelModel> imovelFindAll(Pageable pageable) {
        return imovelService.findAll(pageable);
    }
    public Optional<ImovelModel> imovelFindById(Long id) {
        return imovelService.findById(id);
    }

    //Contrato
    @Transactional
    public ContratoModel contratoSave(ContratoModel contratoModel) {
        if (!contratoModel.getDataFim().isAfter(contratoModel.getDataInicio())) {
            throw new PeriodoInvalidoException("A data de fim deve ser posterior à data de início do contrato.");
        }

        var imovelOptional = imovelService.findById(contratoModel.getImovel().getId());
        if (imovelOptional.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Imóvel not found.");
        }

        var imovel = imovelOptional.get();
        if (imovel.getStatus() != StatusImovelEnum.DISPONIVEL) {
            throw new ImovelIndisponivelException("Imóvel não está disponível para contrato.");
        }

        var inquilinoOptional = clienteService.findById(contratoModel.getInquilino().getId());
        if (inquilinoOptional.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Inquilino not found.");
        }

        var inquilino = inquilinoOptional.get();
        if (imovel.getProprietario().getId().equals(inquilino.getId())) {
            throw new AutolocacaoException("O inquilino não pode ser o proprietário do imóvel.");
        }

        if (contratoService.existsConflitoVigencia(
                imovel.getId(),
                StatusContratoEnum.ATIVO,
                contratoModel.getDataFim(),
                contratoModel.getDataInicio())) {
            throw new ConflitoVigenciaException("Já existe contrato ativo para este imóvel no período informado.");
        }

        contratoModel.setImovel(imovel);
        contratoModel.setInquilino(inquilino);
        var contratoSalvo = contratoService.save(contratoModel);
        imovel.setStatus(StatusImovelEnum.ALUGADO);
        imovelService.save(imovel);

        return contratoSalvo;
    }

    @Transactional
    public ContratoModel contratoUpdate(Long id, ContratoModel contratoModel) {
        var contratoOptional = contratoService.findById(id);
        if (contratoOptional.isEmpty()) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Contrato não encontrado."
            );
        }
        var contrato = contratoOptional.get();

        // Verifica se o contrato está ativo
        if (contrato.getStatus() != StatusContratoEnum.ATIVO) {
            throw new ContratoEncerradoException(
                    "Somente contratos ativos podem ser atualizados."
            );
        }

        // Verifica se o período é válido
        if (!contratoModel.getDataFim().isAfter(contratoModel.getDataInicio())) {
            throw new PeriodoInvalidoException(
                    "A data de fim deve ser posterior à data de início do contrato."
            );
        }

        // Verifica se existe outro contrato no mesmo período
        if (contratoService.existsConflitoVigenciaIgnorandoContrato(
                contrato.getImovel().getId(),
                StatusContratoEnum.ATIVO,
                contratoModel.getDataFim(),
                contratoModel.getDataInicio(),
                id
        )) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Já existe outro contrato ativo para este imóvel no período informado."
            );
        }

        // Atualiza somente os campos permitidos
        contrato.setDataInicio(contratoModel.getDataInicio());
        contrato.setDataFim(contratoModel.getDataFim());
        contrato.setValor(contratoModel.getValor());

        return contratoService.save(contrato);
    }

    @Transactional
    public ContratoModel contratoEncerrar(Long id) {
        var contratoOptional= contratoService.findById(id);

        if (contratoOptional.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Contrato não encontrado");
        }

        var contrato = contratoOptional.get();
        if (contrato.getStatus() == StatusContratoEnum.ENCERRADO) {
            throw new ContratoEncerradoException("Esse contrato já está encerrado");
        }
        contrato.setStatus(StatusContratoEnum.ENCERRADO);
        var contratoSalvo = contratoService.save(contrato);
        var imovel = contrato.getImovel();
        imovel.setStatus(StatusImovelEnum.DISPONIVEL);
        imovelService.save(imovel);
        return contratoSalvo;
    }

    // Deletar contrato
    @Transactional
    public void contratoDelete(Long id) {
        var contratoOptional = contratoService.findById(id);
        if (contratoOptional.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Contrato não encontrado");
        }

        var contrato = contratoOptional.get();
        if (contrato.getStatus()== StatusContratoEnum.ATIVO) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Não é possível excluir um contrato ativo");
        }

        if (!contrato.getPagamentos().isEmpty()) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Não é possível excluir um contrato que possui pagamentos vinculados");
        }

        contratoService.delete(contrato);
    }
    public Page<ContratoModel> contratoFindAll(Pageable pageable) {
        return contratoService.findAll(pageable);
    }
    public Optional<ContratoModel> contratoFindById(Long id) {
        return contratoService.findById(id);
    }

    //Pagamento
    public PagamentoModel pagamentoSave(PagamentoModel pagamentoModel) {
        var contratoOptional = contratoService.findById(pagamentoModel.getContrato().getId());
        if (contratoOptional.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Contrato não encontrado");
        }
        var contrato = contratoOptional.get();
        if (contrato.getStatus() == StatusContratoEnum.ENCERRADO) {
            throw new ContratoEncerradoException("Não é possível registrar pagamento em um contrato encerrado.");
        }
        return pagamentoService.save(pagamentoModel);
    }
    @Transactional
    public PagamentoModel pagamentoRegistrar(Long id){
        var pagamentoOptional = pagamentoService.findById(id);
        if (pagamentoOptional.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Pagamento não encontrado");
        }

        var pagamento = pagamentoOptional.get();
        if (pagamento.getStatus()== StatusPagamentoEnum.PAGO){
            throw new PagamentoJaRealizadoException("Esse pagamento já foi realizado");
        }

        var contrato= pagamento.getContrato();
        if(contrato.getStatus()== StatusContratoEnum.ENCERRADO){
            throw new ContratoEncerradoException("Não é possível registrar pagamento em um contrato encerrado.");
        }

        pagamento.setDataPagamento(LocalDate.now());
        if(pagamento.getDataPagamento().isAfter(pagamento.getDataVencimento())){
            pagamento.setMulta(pagamento.getValor().multiply(BigDecimal.valueOf(0.02)).setScale(2, RoundingMode.HALF_UP));
        } else{
            pagamento.setMulta(BigDecimal.ZERO);
        }
        pagamento.setStatus(StatusPagamentoEnum.PAGO);
        return pagamentoService.save(pagamento);
    }

    // Atualizar pagamento
    @Transactional
    public PagamentoModel pagamentoUpdate(Long id, PagamentoModel pagamentoModel) {
        var pagamentoOptional = pagamentoService.findById(id);
        if (pagamentoOptional.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Pagamento não encontrado");
        }
        var pagamento = pagamentoOptional.get();
        if (pagamento.getStatus() == StatusPagamentoEnum.PAGO) {
            throw new PagamentoJaRealizadoException(
                    "Não é possível atualizar um pagamento que já foi realizado"
            );
        }
        if (pagamento.getContrato().getStatus() == StatusContratoEnum.ENCERRADO) {
            throw new ContratoEncerradoException(
                    "Não é possível atualizar um pagamento de um contrato encerrado"
            );
        }
        pagamento.setDataVencimento(pagamentoModel.getDataVencimento());
        pagamento.setValor(pagamentoModel.getValor());

        return pagamentoService.save(pagamento);
    }

    @Transactional
    public void pagamentoDelete(Long id) {
        var pagamentoOptional= pagamentoService.findById(id);
        if (pagamentoOptional.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Pagamento não encontrado.");
        }
        var pagamento = pagamentoOptional.get();
        if (pagamento.getStatus() == StatusPagamentoEnum.PAGO) {
            throw new PagamentoJaRealizadoException("Não é possível excluir um pagamento que já foi realizado");
        }
        pagamentoService.delete(pagamento);
    }
    public Page<PagamentoModel> pagamentoFindAll(Pageable pageable) {
        return pagamentoService.findAll(pageable);
    }
    public Optional<PagamentoModel> pagamentoFindById(Long id) {
        return pagamentoService.findById(id);
    }
}
