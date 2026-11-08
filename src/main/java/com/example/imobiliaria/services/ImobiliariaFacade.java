package com.example.imobiliaria.services;

import com.example.imobiliaria.models.ClienteModel;
import com.example.imobiliaria.models.ContratoModel;
import com.example.imobiliaria.models.ImovelModel;
import com.example.imobiliaria.models.PagamentoModel;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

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
    public void clienteDelete(ClienteModel clienteModel) {
        clienteService.delete(clienteModel);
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
    public void imovelDelete(ImovelModel imovelModel) {
        imovelService.delete(imovelModel);
    }
    public Page<ImovelModel> imovelFindAll(Pageable pageable) {
        return imovelService.findAll(pageable);
    }
    public Optional<ImovelModel> imovelFindById(Long id) {
        return imovelService.findById(id);
    }

    //Contrato
    public ContratoModel contratoSave(ContratoModel contratoModel) {
        return contratoService.save(contratoModel);
    }
    public void contratoDelete(ContratoModel contratoModel) {
        contratoService.delete(contratoModel);
    }
    public Page<ContratoModel> contratoFindAll(Pageable pageable) {
        return contratoService.findAll(pageable);
    }
    public Optional<ContratoModel> contratoFindById(Long id) {
        return contratoService.findById(id);
    }

    //Pagamento
    public PagamentoModel pagamentoSave(PagamentoModel pagamentoModel) {
        return pagamentoService.save(pagamentoModel);
    }
    public void pagamentoDelete(PagamentoModel pagamentoModel) {
        pagamentoService.delete(pagamentoModel);
    }
    public Page<PagamentoModel> pagamentoFindAll(Pageable pageable) {
        return pagamentoService.findAll(pageable);
    }
    public Optional<PagamentoModel> pagamentoFindById(Long id) {
        return pagamentoService.findById(id);
    }
}
