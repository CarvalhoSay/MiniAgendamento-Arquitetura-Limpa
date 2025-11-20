package com.saymon.miniagendamentox.infrastructure.presentation;

import com.saymon.miniagendamentox.core.entities.Agendamento;
import com.saymon.miniagendamentox.core.usecases.*;
import com.saymon.miniagendamentox.infrastructure.dto.AgendamentoCreateRequest;
import com.saymon.miniagendamentox.infrastructure.dto.AgendamentoResponse;
import com.saymon.miniagendamentox.infrastructure.dto.AgendamentoUpdateRequest;
import com.saymon.miniagendamentox.infrastructure.mapper.AgendamentoCreateMapper;
import com.saymon.miniagendamentox.infrastructure.mapper.AgendamentoResponseMapper;
import com.saymon.miniagendamentox.infrastructure.mapper.AgendamentoUpdateRequestMapper;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

@RestController
@RequestMapping("/api/agendamentos")
public class AgendamentoController {

    private final CriarAgendamentoUseCase criarAgendamentoUseCase;
    private final BuscarAgendamentoPorIdUseCase buscarAgendamentoPorIdUseCase;
    private final AtualizarAgendamentoUseCase atualizarAgendamentoUseCase;
    private final CancelarAgendamentoUseCase cancelarAgendamentoUseCase;
    private final ConcluirAgendamentoUseCase concluirAgendamentoUseCase;
    private final AgendamentoCreateMapper agendamentoCreateMapper;
    private final AgendamentoResponseMapper agendamentoResponseMapper;
    private final AgendamentoUpdateRequestMapper agendamentoUpdateRequestMapper;


    public AgendamentoController(CriarAgendamentoUseCase criarAgendamentoUseCase, BuscarAgendamentoPorIdUseCase buscarAgendamentoPorIdUseCase, AtualizarAgendamentoUseCase atualizarAgendamentoUseCase, CancelarAgendamentoUseCase cancelarAgendamentoUseCase, ConcluirAgendamentoUseCase concluirAgendamentoUseCase, AgendamentoCreateMapper agendamentoCreateMapper, AgendamentoResponseMapper agendamentoResponseMapper, AgendamentoUpdateRequestMapper agendamentoUpdateRequestMapper) {
        this.criarAgendamentoUseCase = criarAgendamentoUseCase;
        this.buscarAgendamentoPorIdUseCase = buscarAgendamentoPorIdUseCase;
        this.atualizarAgendamentoUseCase = atualizarAgendamentoUseCase;
        this.cancelarAgendamentoUseCase = cancelarAgendamentoUseCase;
        this.concluirAgendamentoUseCase = concluirAgendamentoUseCase;
        this.agendamentoCreateMapper = agendamentoCreateMapper;
        this.agendamentoResponseMapper = agendamentoResponseMapper;
        this.agendamentoUpdateRequestMapper = agendamentoUpdateRequestMapper;
    }


   @PostMapping
   public ResponseEntity<Map<String, Object>> criarAgendamento(@RequestBody AgendamentoCreateRequest request){
        Agendamento agendamento = criarAgendamentoUseCase.execute(agendamentoCreateMapper.toEntity(request));

        Map<String, Object> response = new HashMap<>();
        response.put("Mensagem", "Agendamento criado");

        return ResponseEntity.ok(response);
   }

   @GetMapping("/{id}")
   public ResponseEntity<AgendamentoResponse> buscarPorId(@PathVariable Long id){
        return ResponseEntity.ok(agendamentoResponseMapper.toDto(buscarAgendamentoPorIdUseCase.execute(id)));
   }

   @PutMapping("/{id}")
    public ResponseEntity<Map<String, Object>> atualizarAgendamento (@PathVariable Long id, @RequestBody AgendamentoUpdateRequest updateRequest){
        Agendamento existente = buscarAgendamentoPorIdUseCase.execute(id);
        if(existente == null){
            return ResponseEntity.notFound().build();
        }
        Agendamento atualizado = atualizarAgendamentoUseCase.execute(agendamentoUpdateRequestMapper.merge(existente, updateRequest));
        Map<String, Object> response = new HashMap<>();
        response.put("Mensagem: ", "Atualizacao realizada com sucesso!");
        response.put("agendamento: ", agendamentoResponseMapper.toDto(atualizado));
        return ResponseEntity.ok(response);
   }

   @PutMapping("/{id}/cancelar")
   public ResponseEntity<Map<String, Object>> cancelarAgendamento (@PathVariable Long id) {
        Agendamento existente = buscarAgendamentoPorIdUseCase.execute(id);
        if(existente == null){
            return ResponseEntity.notFound().build();
        }

        Agendamento cancelado = cancelarAgendamentoUseCase.execute(id);
        Map<String, Object> response = new HashMap<>();
        response.put("mensagem", "Agendamento cancelado com sucesso");
        response.put("agendamento", agendamentoResponseMapper.toDto(cancelado));

        return ResponseEntity.ok(response);

    }

    @PutMapping("/{id}/concluir")
    public ResponseEntity<Map<String, Object>> concluirAgendamento (@PathVariable Long id) {
        Agendamento existente = buscarAgendamentoPorIdUseCase.execute(id);
        if(existente == null){
            return ResponseEntity.notFound().build();
        }

        Agendamento cancelado = concluirAgendamentoUseCase.execute(id);
        Map<String, Object> response = new HashMap<>();
        response.put("mensagem", "Agendamento concluido com sucesso");
        response.put("agendamento", agendamentoResponseMapper.toDto(cancelado));

        return ResponseEntity.ok(response);


    }



}


