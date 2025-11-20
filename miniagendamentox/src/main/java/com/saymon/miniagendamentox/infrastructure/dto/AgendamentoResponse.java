package com.saymon.miniagendamentox.infrastructure.dto;

import com.saymon.miniagendamentox.core.enums.StatusAgendamento;


import java.time.LocalDateTime;

public record AgendamentoResponse(

        Long id,
        String titulo,
        String descricao,
        LocalDateTime dataInicio,
        LocalDateTime dataFim,
        StatusAgendamento status,
        String usuario,
        LocalDateTime criadoEm,
        LocalDateTime atualizadoEm) {
}
