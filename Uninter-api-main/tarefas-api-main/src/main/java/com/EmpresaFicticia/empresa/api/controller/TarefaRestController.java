package com.EmpresaFicticia.empresa.api.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.EmpresaFicticia.empresa.api.entity.Tarefa;
import com.EmpresaFicticia.empresa.api.service.TarefaService;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/tarefas")
public class TarefaRestController {

    @Autowired
    private TarefaService service;

    
    @PostMapping
    public ResponseEntity<Tarefa> criar(@Valid @RequestBody Tarefa tarefa) {
        service.salvar(tarefa);
        return ResponseEntity.status(HttpStatus.CREATED).body(tarefa);
    }

    
    @PostMapping("/lote")
    public ResponseEntity<List<Tarefa>> criarVarias(@RequestBody List<Tarefa> tarefas) {
        List<Tarefa> tarefasSalvas = service.salvarTodas(tarefas);
        return ResponseEntity.status(HttpStatus.CREATED).body(tarefasSalvas);
    }

    
    @GetMapping
    public ResponseEntity<List<Tarefa>> listar() {
        return ResponseEntity.ok(service.buscaTodos());
    }

    
    @GetMapping("/{id}")
    public ResponseEntity<Tarefa> buscarPorId(@PathVariable("id") Long id) {
        Tarefa tarefa = service.buscarPorId(id);
        if (tarefa == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(tarefa);
    }

    
    @PutMapping("/{id}")
    public ResponseEntity<Tarefa> atualizar(@PathVariable("id") Long id, @Valid @RequestBody Tarefa tarefa) {
        if (service.buscarPorId(id) == null) {
            return ResponseEntity.notFound().build();
        }
        tarefa.setId(id); 
        service.editar(tarefa);
        return ResponseEntity.ok(tarefa);
    }

    
    @DeleteMapping("/{id}")
    public ResponseEntity<Tarefa> deletar(@PathVariable("id") Long id) {
        Tarefa tarefa = service.buscarPorId(id); 
        if (tarefa == null) {
            return ResponseEntity.notFound().build(); 
        }
        service.excluir(id); 
        return ResponseEntity.ok(tarefa); 
    }
}

