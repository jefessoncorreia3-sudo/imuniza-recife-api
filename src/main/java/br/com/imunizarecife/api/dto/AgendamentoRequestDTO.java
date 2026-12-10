package br.com.imunizarecife.api.dto;

import java.time.LocalDateTime;

public record AgendamentoRequestDTO(
        Long usuarioId,
        Long unidadeId,
        Long imunizanteId,
        LocalDateTime dataAgendamento
) {}