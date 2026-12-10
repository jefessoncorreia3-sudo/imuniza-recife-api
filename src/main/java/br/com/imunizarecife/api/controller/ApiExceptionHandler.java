package br.com.imunizarecife.api.controller;

import br.com.imunizarecife.api.dto.ErroResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.List;

@RestControllerAdvice
public class ApiExceptionHandler {

    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<ErroResponse> tratarRuntimeException(RuntimeException ex) {
        ErroResponse erro = new ErroResponse(ex.getMessage(), List.of());
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(erro);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErroResponse> tratarValidacao(MethodArgumentNotValidException ex) {
        List<ErroResponse.ErroCampo> erros = ex.getBindingResult().getFieldErrors().stream()
                .map(e -> new ErroResponse.ErroCampo(e.getField(), e.getDefaultMessage()))
                .toList();

        ErroResponse erroResponse = new ErroResponse("Revise os campos informados.", erros);
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(erroResponse);
    }
}