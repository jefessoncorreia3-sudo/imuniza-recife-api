package br.com.imunizarecife.api.dto;

import br.com.imunizarecife.api.domain.Agendamento;

public record AgendamentoResponseDTO(
        String mensagem,
        Agendamento agendamento
) {}