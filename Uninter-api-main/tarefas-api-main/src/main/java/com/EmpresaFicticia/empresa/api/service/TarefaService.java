package com.EmpresaFicticia.empresa.api.service;

import java.util.List;
import com.EmpresaFicticia.empresa.api.entity.Tarefa;

public interface TarefaService {
	void salvar(Tarefa tarefa);
	

	List<Tarefa> salvarTodas(List<Tarefa> tarefas);
	
	void editar(Tarefa tarefa);
	void excluir(Long id);
	Tarefa buscarPorId(Long id);
	List<Tarefa> buscaTodos();
}

