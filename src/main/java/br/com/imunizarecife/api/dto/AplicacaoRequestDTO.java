package br.com.imunizarecife.api.dto;

public record AplicacaoRequestDTO(
        String agendamentoId,
        Long loteId,
        Integer doseNumero,
        String cpfAplicador
) {}