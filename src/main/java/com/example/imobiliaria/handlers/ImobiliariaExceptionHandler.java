package com.example.imobiliaria.handlers;

import com.example.imobiliaria.dtos.StandardErrorMessageDto;
import com.example.imobiliaria.exceptions.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import java.util.Date;

@ControllerAdvice
public class ImobiliariaExceptionHandler extends ResponseEntityExceptionHandler {
    @ExceptionHandler({
            AlreadyExistsException.class,
            ConflitoVigenciaException.class,
            ImovelIndisponivelException.class,
            ContratoEncerradoException.class,
            PagamentoJaRealizadoException.class,
            ImovelAlugadoException.class
    })
    public ResponseEntity<StandardErrorMessageDto> handleConflictException(RuntimeException e) {
        StandardErrorMessageDto error = new StandardErrorMessageDto(new Date(), HttpStatus.CONFLICT.value(), e.getMessage()
        );
        return new ResponseEntity<>(error, HttpStatus.CONFLICT);
    }

    // Trata a tentativa de autolocação
    @ExceptionHandler(AutolocacaoException.class)
    public ResponseEntity<StandardErrorMessageDto> handleAutolocacaoException(AutolocacaoException e) {
        StandardErrorMessageDto error = new StandardErrorMessageDto(new Date(), HttpStatus.UNPROCESSABLE_ENTITY.value(), e.getMessage());
        return new ResponseEntity<>(error, HttpStatus.UNPROCESSABLE_ENTITY);
    }

    // Retorna 400 porque as datas informadas estão incorretas
    @ExceptionHandler(PeriodoInvalidoException.class)
    public ResponseEntity<StandardErrorMessageDto> handlePeriodoInvalidoException(PeriodoInvalidoException e) {
        StandardErrorMessageDto error= new StandardErrorMessageDto(new Date(), HttpStatus.BAD_REQUEST.value(), e.getMessage());
        return new ResponseEntity<>(error, HttpStatus.BAD_REQUEST);
    }
}