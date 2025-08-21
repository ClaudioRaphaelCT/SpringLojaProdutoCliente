package com.raphael.financeiro.advice;

import com.raphael.financeiro.dto.api.ExceptionResponse;
import com.raphael.financeiro.dto.api.SimpleExceptionResponse;
import com.raphael.financeiro.exceptions.NotFoundException;
import com.raphael.financeiro.exceptions.RecursoNaoEncontradoException;
import com.raphael.financeiro.utils.MessageService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.util.HashMap;
import java.util.Map;

@ControllerAdvice
@AllArgsConstructor
public class HandlerException {
    private final MessageService message;

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ExceptionResponse> handlerExceptions(MethodArgumentNotValidException ex) {
        Map<String, String> erros = new HashMap<>();
        ex.getBindingResult().getFieldErrors().forEach(fieldError -> {
            var mensagem = message.getMessage(fieldError.getDefaultMessage());
            erros.put(fieldError.getField(), mensagem);
        });
        var response = new ExceptionResponse(
                "Erro no envio da requisição",
                erros
        );
        return ResponseEntity.badRequest().body(response);
    }

    @ExceptionHandler(NotFoundException.class)
    public ResponseEntity<SimpleExceptionResponse> notFoundException(NotFoundException ex) {
        var response = new SimpleExceptionResponse(ex.getMessage());
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
    }

    @ExceptionHandler(RecursoNaoEncontradoException.class)
    public ResponseEntity<SimpleExceptionResponse> recursoNaoEncontradoException(RecursoNaoEncontradoException ex) {
        var response = new SimpleExceptionResponse(ex.getMessage());
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
    }
}
