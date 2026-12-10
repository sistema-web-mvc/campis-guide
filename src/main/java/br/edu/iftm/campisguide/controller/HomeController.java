package br.edu.iftm.campisguide.controller;

import br.edu.iftm.campisguide.service.LocalService;
import br.edu.iftm.campisguide.repository.QrCodeRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {
    public HomeController(LocalService localService, QrCodeRepository qrCodeRepository) {
        this.localService = localService;
        this.qrCodeRepository = qrCodeRepository;
    }


    private final LocalService localService;
    private final QrCodeRepository qrCodeRepository;

    @GetMapping({"/", "/index"})
    public String inicio(Model model) {
        model.addAttribute("locais", localService.listarTodos());
        return "index";
    }

    @GetMapping("/encontrar-sala")
    public String encontrarSala(Model model) {
        model.addAttribute("locais", localService.listarTodos());
        return "encontrar-sala";
    }

    @GetMapping("/configurar-mapa")
    public String configurarMapa(Model model) {
        model.addAttribute("locais", localService.listarTodos());
        return "configurar-mapa";
    }

    @GetMapping("/qrcodes")
    public String qrcodes(Model model) {
        model.addAttribute("qrcodes", qrCodeRepository.listarTodos());
        return "qrcodes";
    }
}
