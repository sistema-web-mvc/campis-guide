package br.edu.iftm.campisguide.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import br.edu.iftm.campisguide.model.Estudante;
import br.edu.iftm.campisguide.service.EstudanteService;
import jakarta.validation.Valid;

@Controller
@RequestMapping("/estudantes")
public class EstudanteController {
    public EstudanteController(EstudanteService estudanteService) {
        this.estudanteService = estudanteService;
    }


    private final EstudanteService estudanteService;

    @GetMapping({ "", "/listar" })
    public String listar(
            @RequestParam(required = false) String busca,
            @RequestParam(defaultValue = "nome") String ordenarPor,
            @RequestParam(defaultValue = "asc") String direcao,
            Model model) {

        model.addAttribute("estudantes", estudanteService.listar(busca, ordenarPor, direcao));
        model.addAttribute("busca", busca);
        model.addAttribute("ordenarPor", ordenarPor);
        model.addAttribute("direcao", direcao);
        return "estudantes/lista";
    }

    @GetMapping("/novo")
    public String novo(Model model) {
        model.addAttribute("estudante", new Estudante());
        return "estudantes/formulario";
    }

    @PostMapping("/salvar")
    public String salvar(@Valid @ModelAttribute("estudante") Estudante estudante,
            BindingResult result,
            RedirectAttributes redirectAttributes) {

        if (result.hasErrors()) {
            return "estudantes/formulario";
        }

        try {
            boolean novo = estudante.getId() == null;
            estudanteService.salvar(estudante);

            if (novo) {
                redirectAttributes.addFlashAttribute(
                        "mensagem", "Cadastro realizado com sucesso!");
                return "redirect:/estudantes/listar";
            } else {
                redirectAttributes.addFlashAttribute(
                        "mensagem", "Estudante atualizado com sucesso!");
                return "redirect:/estudantes/listar";
            }
        } catch (IllegalArgumentException e) {
            String[] partes = e.getMessage().split(":", 2);
            if (partes.length == 2) {
                result.rejectValue(partes[0], "erro.duplicado", partes[1]);
            } else {
                result.reject("erro.negocio", e.getMessage());
            }
            return "estudantes/formulario";
        }
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Long id, Model model) {
        Estudante estudante = estudanteService.buscarPorIdOuFalhar(id);
        model.addAttribute("estudante", estudante);
        return "estudantes/formulario";
    }

    @PostMapping("/excluir/{id}")
    public String excluir(@PathVariable Long id,
            RedirectAttributes redirectAttributes) {
        estudanteService.excluir(id);
        redirectAttributes.addFlashAttribute("mensagem", "Estudante excluído com sucesso!");
        return "redirect:/estudantes/listar";
    }
}