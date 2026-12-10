package br.com.imunizarecife.api.dto;

import java.util.List;

public record ErroResponse(
        String mensagem,
        List<ErroCampo> erros
) {
    public record ErroCampo(String campo, String mensagem) {}
}