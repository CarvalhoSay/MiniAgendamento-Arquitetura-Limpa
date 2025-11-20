package com.saymon.miniagendamentox.core.usecases;

import com.saymon.miniagendamentox.core.entities.Agendamento;
import com.saymon.miniagendamentox.core.gateway.AgendamentoGateway;

public class BuscarAgendamentoPorIdUseCaseImpl implements BuscarAgendamentoPorIdUseCase{

    private final AgendamentoGateway agendamentoGateway;

    public BuscarAgendamentoPorIdUseCaseImpl(AgendamentoGateway agendamentoGateway) {
        this.agendamentoGateway = agendamentoGateway;
    }


    @Override
    public Agendamento execute(Long id) {

        var agendamento = agendamentoGateway.buscarAgendamentoPorId(id);
        if(agendamento == null) {
            throw new IllegalArgumentException("Agendamento nao encontrado");
        }

        return agendamento;
    }
}
