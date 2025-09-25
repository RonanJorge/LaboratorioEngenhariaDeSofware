package com.example.frota.marca;
 
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
 
@Controller
@RequestMapping("/marca")
public class MarcaController {
 	
//	@Autowired
//	private MarcaRepository marcaRepository;
  
 	@Autowired
 	private MarcaService marcaService;
 	
	@GetMapping              
	public String carregaPaginaListagem(Model model){ 
		System.out.println("Acessando /marca/listagem");
		model.addAttribute("lista", marcaService.procurarTodos());
		return "marca/listagem";              
	} 

 	@GetMapping ("/formulario")             
	public String carregaPaginaFormulario(Long id, Model model) {
		if(id != null) {
			var marca = marcaService.procurarPorId(id);
			model.addAttribute("marca", marca);
		}
		return "marca/formulario";     
	}
 	
//	@GetMapping ("/formulario")             
//	public String carregaPaginaFormulario(Model model){
//		return "marca/formulario";              
//	}
	
	@PutMapping
	@Transactional
	public String atualizar (DadosAtualizacaoMarca dados) {
		var marca = marcaService.procurarPorId(dados.id());
		marca.atualizarInformacoes(dados);
		return "redirect:marca";
	}
 
	
	
	// Método para gravar/atualizar o formulário 

	@PostMapping ("/salvar")
	@Transactional
	public String salvarMarca(@ModelAttribute Marca marca,
			BindingResult result,
			RedirectAttributes redirectAttributes) {
		if (result.hasErrors()) {
            return "marca/form";
        }
        marcaService.save(marca);
        redirectAttributes.addFlashAttribute("message", marca.getId() != 0L ? "Marca atualizada com sucesso!" : "Marca salva com sucesso!");
        return "redirect:/marca/listagem";
	}
	
	@DeleteMapping
	@Transactional
	public String excluir (Long id) {
		marcaService.apagarPorId(id);
		return "redirect:marca";
	}
	
	@PostMapping
	@Transactional
	public String cadastrar (@Valid DadosCadastroMarca dados) {
		marcaService.save(new Marca(dados));
		return "redirect:marca";
	}
 
 
}

 