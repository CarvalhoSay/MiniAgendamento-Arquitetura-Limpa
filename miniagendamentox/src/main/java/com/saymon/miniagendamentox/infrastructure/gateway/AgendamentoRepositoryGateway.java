package com.saymon.miniagendamentox.infrastructure.gateway;

import com.saymon.miniagendamentox.core.entities.Agendamento;
import com.saymon.miniagendamentox.core.enums.StatusAgendamento;
import com.saymon.miniagendamentox.core.gateway.AgendamentoGateway;
import com.saymon.miniagendamentox.infrastructure.mapper.AgendamentoEntityMapper;
import com.saymon.miniagendamentox.infrastructure.persitence.AgendamentoEntity;
import com.saymon.miniagendamentox.infrastructure.persitence.AgendamentoRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class AgendamentoRepositoryGateway implements AgendamentoGateway {

    private final AgendamentoRepository repository;
    private final AgendamentoEntityMapper entityMapper;

    public AgendamentoRepositoryGateway(AgendamentoRepository repository, AgendamentoEntityMapper entityMapper){
        this.repository = repository;
        this.entityMapper = entityMapper;
    }


   @Override
    public Agendamento criarAgendamento(Agendamento agendamento) {

        validarIntervalo(agendamento.dataInicio(), agendamento.dataFim());
        checkConflito(agendamento.usuario(), agendamento.dataInicio(),agendamento.dataFim(), agendamento.id());

        AgendamentoEntity agendamentoEntity = repository.save(entityMapper.ToEntity(agendamento));
        return entityMapper.toDomain(agendamentoEntity);

    }

    @Override
    public Agendamento buscarAgendamentoPorId(Long id) {
      return repository.findById(id)
              .map(entityMapper::toDomain)
              .orElse(null);
    }

    @Override
    public Agendamento atualizarAgendamento(Agendamento agendamento) {
       return entityMapper.toDomain(repository.save(entityMapper.ToEntity(agendamento)));
    }

    @Override
    public Agendamento cancelarAgendamento(Long id) {
        var existente = repository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Agendamento nao encontrado"));

        existente.setStatus(StatusAgendamento.CANCELADO);
        existente.setAtualizadoEm(LocalDateTime.now());

        return entityMapper.toDomain(repository.save(existente));
    }

    @Override
    public Agendamento concluirAgendamento(Long id) {
        var existente = repository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Agendamento nao encontrado"));

        existente.setStatus(StatusAgendamento.CONCLUIDO);
        existente.setAtualizadoEm(LocalDateTime.now());

        return entityMapper.toDomain(repository.save(existente));
    }


    private void validarIntervalo(LocalDateTime inicio, LocalDateTime fim){
        if (inicio == null || fim == null || !inicio.isBefore(fim)){
            throw new IllegalArgumentException("Intervalo invalido");
        }
    }

    private void checkConflito(String usuario, LocalDateTime inicio, LocalDateTime fim, Long ignoreId){
        boolean conflito = repository.existsConflito(usuario, inicio, fim, ignoreId);

        if(conflito){
            throw new IllegalArgumentException("Conflito de Agenda");
        }

    }
}
