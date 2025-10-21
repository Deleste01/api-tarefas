package br.edu.api.controller;

import br.edu.api.model.Tarefa;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@RestController
@RequestMapping("/tarefas")
@CrossOrigin(origins = "*")
public class TarefaController {

    private final List<Tarefa> tarefas = new ArrayList<>();
    private final AtomicLong counter = new AtomicLong(1);

    // POST /tarefas
    @PostMapping
    public ResponseEntity<Tarefa> criarTarefa(@RequestBody Tarefa tarefa) {
        Long id = counter.getAndIncrement();
        tarefa.setId(id);
        tarefas.add(tarefa);
        return ResponseEntity.status(201).body(tarefa);
    }

    // GET /tarefas
    @GetMapping
    public List<Tarefa> listarTarefas() {
        return tarefas;
    }

    // PUT /tarefas/{id}
    @PutMapping("/{id}")
    public ResponseEntity<?> atualizarTarefa(@PathVariable Long id, @RequestBody Tarefa atualizacao) {
        for (Tarefa t : tarefas) {
            if (t.getId().equals(id)) {
                if (atualizacao.getDescricao() != null) t.setDescricao(atualizacao.getDescricao());
                if (atualizacao.getResponsavel() != null) t.setResponsavel(atualizacao.getResponsavel());
                if (atualizacao.getDataEntrega() != null) t.setDataEntrega(atualizacao.getDataEntrega());
                return ResponseEntity.ok(t);
            }
        }
        return ResponseEntity.status(404).body("Tarefa não encontrada");
    }

    // DELETE /tarefas/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deletarTarefa(@PathVariable Long id) {
        boolean removed = tarefas.removeIf(t -> t.getId().equals(id));
        if (removed) {
            return ResponseEntity.ok("Tarefa excluída com sucesso");
        } else {
            return ResponseEntity.status(404).body("Tarefa não encontrada");
        }
    }
}
