package com.example.frota.controller;

import com.example.frota.caminhao.Caminhao;
import com.example.frota.caminhao.CaminhaoRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/caminhao")
public class CaminhaoController {

    @Autowired
    private CaminhaoRepository repository;

    // 1. Listar todos os caminhões
    @GetMapping
    public String listar(Model model) {
        model.addAttribute("lista", repository.findAll(Sort.by("modelo").ascending()));
        return "caminhao/listagem";
    }

    // 2. Mostrar formulário para novo caminhão
    @GetMapping("/formulario")
    public String formulario(Model model) {
        model.addAttribute("caminhao", new Caminhao());
        return "caminhao/formulario";
    }

    // 3. Receber dados do formulário e salvar
    @PostMapping
    public String salvar(@ModelAttribute Caminhao caminhao) {
        repository.save(caminhao);
        return "redirect:/caminhao";
    }
    
 
}