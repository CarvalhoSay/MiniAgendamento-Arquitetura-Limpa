package com.saymon.miniagendamentox.core.usecases;

import com.saymon.miniagendamentox.core.entities.Agendamento;

public interface CancelarAgendamentoUseCase {

    Agendamento execute(Long id);

}
