package com.saymon.miniagendamentox.core.usecases;

import com.saymon.miniagendamentox.core.entities.Agendamento;

public interface BuscarAgendamentoPorIdUseCase {

    Agendamento execute(Long id);

}
