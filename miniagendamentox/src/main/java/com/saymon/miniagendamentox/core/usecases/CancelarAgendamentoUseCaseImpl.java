package com.saymon.miniagendamentox.core.usecases;

import com.saymon.miniagendamentox.core.entities.Agendamento;
import com.saymon.miniagendamentox.core.gateway.AgendamentoGateway;

public class CancelarAgendamentoUseCaseImpl implements CancelarAgendamentoUseCase{

    private final AgendamentoGateway agendamentoGateway;

    public CancelarAgendamentoUseCaseImpl(AgendamentoGateway agendamentoGateway){
        this.agendamentoGateway = agendamentoGateway;
    }

    @Override
    public Agendamento execute(Long id) {

        if(agendamentoGateway.buscarAgendamentoPorId(id) == null) {
            throw new IllegalArgumentException("Agendamento nao encontrado");
        }

        return agendamentoGateway.cancelarAgendamento(id);
    }
}
