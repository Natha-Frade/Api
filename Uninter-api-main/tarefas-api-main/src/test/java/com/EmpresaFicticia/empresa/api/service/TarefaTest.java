package com.EmpresaFicticia.empresa.api.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;

import java.time.LocalDate;

import org.junit.jupiter.api.MethodOrderer.OrderAnnotation;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

// Certifique-se de que o import para Tarefa está correto (deve ser do pacote 'entity')
import com.EmpresaFicticia.empresa.api.entity.Tarefa;

@SpringBootTest
@TestMethodOrder(OrderAnnotation.class)
public class TarefaTest {

    @Autowired
    private TarefaService service;

    private static Long idDaTarefaSalva; 

    @Test
    @Order(1)
    public void insere() {
        Tarefa novaTarefa = new Tarefa();
        // CORRIGIDO: Voltando a usar setNome, como no seu código original
        novaTarefa.setNome("Revisão de Código Inicial"); 
        novaTarefa.setDataEntrega(LocalDate.of(2025, 9, 15));
        novaTarefa.setResponsavel("Luciane");
        
        service.salvar(novaTarefa);
        
        assertNotNull(novaTarefa.getId(), "O ID da tarefa não deveria ser nulo após salvar.");
        
        idDaTarefaSalva = novaTarefa.getId();
    }

    @Test
    @Order(2)
    public void pesquisaPeloId() {
        Tarefa tarefaEncontrada = service.buscarPorId(idDaTarefaSalva);
        
        assertNotNull(tarefaEncontrada, "A tarefa deveria ter sido encontrada no banco.");
        // CORRIGIDO: Usando getNome para a verificação
        assertEquals("Revisão de Código Inicial", tarefaEncontrada.getNome(), "O nome da tarefa não corresponde.");
    }
    
    @Test
    @Order(3)
    public void atualiza() {
        Tarefa tarefaParaEditar = service.buscarPorId(idDaTarefaSalva);
        // CORRIGIDO: Usando setNome para atualizar
        tarefaParaEditar.setNome("Review Final do Código");
        
        service.editar(tarefaParaEditar);
        
        Tarefa tarefaAtualizada = service.buscarPorId(idDaTarefaSalva);
        // CORRIGIDO: Usando getNome para verificar a atualização
        assertEquals("Review Final do Código", tarefaAtualizada.getNome(), "O nome da tarefa não foi atualizado corretamente.");
    }
    
    @Test
    @Order(4)
    public void remove() {
        service.excluir(idDaTarefaSalva);
        
        Tarefa tarefaRemovida = service.buscarPorId(idDaTarefaSalva);
        assertNull(tarefaRemovida, "A tarefa ainda existe no banco, mas deveria ter sido removida.");
    }
}