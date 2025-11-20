package com.saymon.miniagendamentox.infrastructure.mapper;

import com.saymon.miniagendamentox.core.entities.Agendamento;
import com.saymon.miniagendamentox.infrastructure.dto.AgendamentoResponse;
import org.springframework.stereotype.Component;

@Component
public class AgendamentoResponseMapper {

    public AgendamentoResponse toDto (Agendamento agendamento){
        return new AgendamentoResponse(
            agendamento.id(),
            agendamento.titulo(),
            agendamento.descricao(),
            agendamento.dataInicio(),
            agendamento.dataFim(),
            agendamento.status(),
            agendamento.usuario(),
            agendamento.criadoEm(),
            agendamento.atualizadoEm()
         );
    }

    public Agendamento toEntity(AgendamentoResponse agendamentoResponse){
        return new Agendamento(
                agendamentoResponse.id(),
                agendamentoResponse.titulo(),
                agendamentoResponse.descricao(),
                agendamentoResponse.dataInicio(),
                agendamentoResponse.dataFim(),
                agendamentoResponse.status(),
                agendamentoResponse.usuario(),
                agendamentoResponse.criadoEm(),
                agendamentoResponse.atualizadoEm()
        );
    }


}
