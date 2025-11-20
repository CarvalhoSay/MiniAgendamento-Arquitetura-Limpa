package com.saymon.miniagendamentox.infrastructure.mapper;

import com.saymon.miniagendamentox.core.entities.Agendamento;
import com.saymon.miniagendamentox.infrastructure.persitence.AgendamentoEntity;
import org.springframework.stereotype.Component;

@Component
public class AgendamentoEntityMapper {

    public AgendamentoEntity ToEntity(Agendamento agendamento){
       return AgendamentoEntity.builder()
               .id(agendamento.id())
               .titulo(agendamento.titulo())
               .descricao(agendamento.descricao())
               .dataInicio(agendamento.dataInicio())
               .dataFim(agendamento.dataFim())
               .status(agendamento.status())
               .usuario(agendamento.usuario())
               .criadoEm(agendamento.criadoEm())
               .atualizadoEm(agendamento.atualizadoEm())
               .build();
    }

    public Agendamento toDomain(AgendamentoEntity agendamentoEntity){
        return new Agendamento(
                agendamentoEntity.getId(),
                agendamentoEntity.getTitulo(),
                agendamentoEntity.getDescricao(),
                agendamentoEntity.getDataInicio(),
                agendamentoEntity.getDataFim(),
                agendamentoEntity.getStatus(),
                agendamentoEntity.getUsuario(),
                agendamentoEntity.getCriadoEm(),
                agendamentoEntity.getAtualizadoEm()
        );
    }
}
