package br.com.imunizarecife.api.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public record EstoqueResponseDTO(
        Long id,
        String unidade,
        String bairro,
        String vacina,
        @JsonProperty("quantidade_disponivel")
        Integer quantidadeDisponivel
) {}