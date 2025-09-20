package com.EmpresaFicticia.empresa.api.dao;

import java.util.List;

import com.EmpresaFicticia.empresa.api.entity.Tarefa;

public interface TarefaDao {
	void save(Tarefa tarefa);
	void update(Tarefa tarefa);
	void delete(Long id);
	Tarefa findById(Long id);
	List<Tarefa> findAll();
}