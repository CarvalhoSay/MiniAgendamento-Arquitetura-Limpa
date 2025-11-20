package com.saymon.miniagendamentox.infrastructure.beans;

import com.saymon.miniagendamentox.core.gateway.AgendamentoGateway;
import com.saymon.miniagendamentox.core.usecases.*;
import com.saymon.miniagendamentox.infrastructure.gateway.AgendamentoRepositoryGateway;
import com.saymon.miniagendamentox.infrastructure.mapper.AgendamentoEntityMapper;
import com.saymon.miniagendamentox.infrastructure.persitence.AgendamentoRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class BeanConfiguration {

    @Bean
    public CriarAgendamentoUseCase criarAgendamentoUseCase(AgendamentoGateway agendamentoGateway){
        return new CriarAgendamentoUseCaseImpl(agendamentoGateway);
    }

    @Bean
    public BuscarAgendamentoPorIdUseCase buscarAgendamentoPorIdUseCase(AgendamentoGateway agendamentoGateway){
        return new BuscarAgendamentoPorIdUseCaseImpl(agendamentoGateway);
    }

    @Bean
    public AtualizarAgendamentoUseCase atualizarAgendamentoUseCase(AgendamentoGateway agendamentoGateway){
        return new AtualizarAgendamentoUseCaseImpl(agendamentoGateway);

    }

    @Bean
    public CancelarAgendamentoUseCase cancelarAgendamentoUseCase(AgendamentoGateway agendamentoGateway){
        return new CancelarAgendamentoUseCaseImpl(agendamentoGateway);
    }

    @Bean
    public ConcluirAgendamentoUseCase concluirAgendamentoUseCase(AgendamentoGateway agendamentoGateway){
        return new ConcluirAgendamentoUseCaseImpl(agendamentoGateway);
    }

    @Bean
    public AgendamentoGateway agendamentoGateway(
            AgendamentoRepository repository,
            AgendamentoEntityMapper mapper
    ) {
        return new AgendamentoRepositoryGateway(repository, mapper);
    }



}
