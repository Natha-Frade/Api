package com.EmpresaFicticia.empresa.api.controller;


import jakarta.validation.Valid; 

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.EmpresaFicticia.empresa.api.entity.Tarefa;
import com.EmpresaFicticia.empresa.api.service.TarefaService;

@Controller
@RequestMapping("/tarefas")
public class TarefaController {

	@Autowired
	private TarefaService service;


	@GetMapping("/cadastro")
	public String cadastro(Tarefa tarefa) { 
		return "tarefa/cadastro"; 
	}


	@PostMapping("/salvar")
	public String salvar(@Valid Tarefa tarefa, BindingResult result, RedirectAttributes attr) {

		if (result.hasErrors()) {
			return "tarefa/cadastro";
		}

		
		if (tarefa.getId() == null) {
			service.salvar(tarefa);
			attr.addFlashAttribute("success", "Tarefa salva com sucesso!");
		} else {
			service.editar(tarefa);
			attr.addFlashAttribute("success", "Tarefa editada com sucesso!");
		}
		return "redirect:/tarefas/lista"; 
	}


	@GetMapping("/lista")
	public String listar(Model model) { 
		model.addAttribute("tarefas", service.buscaTodos());
		return "tarefa/lista"; 
	}
	
	
	@GetMapping("/editar/{id}")
	public String preEditar(@PathVariable("id") Long id, Model model) {
		Tarefa tarefa = service.buscarPorId(id);
		if (tarefa != null) {
			model.addAttribute("tarefa", tarefa);
			return "tarefa/cadastro"; 
		}
		return "redirect:/tarefas/lista"; 
	}

	
	@GetMapping("/excluir/{id}")
	public String excluir(@PathVariable("id") Long id, RedirectAttributes attr) {
		service.excluir(id);
		attr.addFlashAttribute("success", "Tarefa excluída com sucesso.");
		return "redirect:/tarefas/lista"; 
	}
}