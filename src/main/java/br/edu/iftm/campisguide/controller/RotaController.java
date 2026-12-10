package br.edu.iftm.campisguide.controller;

import br.edu.iftm.campisguide.repository.CaminhoPontoRepository;
import br.edu.iftm.campisguide.repository.CaminhoRepository;
import br.edu.iftm.campisguide.service.RotaService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import java.util.ArrayList;
import java.util.List;

@Controller
public class RotaController {
    public RotaController(RotaService rotaService, CaminhoRepository caminhoRepository, CaminhoPontoRepository pontoRepository) {
        this.rotaService = rotaService;
        this.caminhoRepository = caminhoRepository;
        this.pontoRepository = pontoRepository;
    }

    private final RotaService rotaService;
    private final CaminhoRepository caminhoRepository;
    private final CaminhoPontoRepository pontoRepository;

    @GetMapping("/rota")
    public String calcular(@RequestParam Long origemId, @RequestParam Long destinoId, Model model) {
        var resultado = rotaService.calcular(origemId, destinoId);
        model.addAttribute("resultado", resultado);
        boolean completas = resultado.encontrada() && resultado.locais().stream()
                .allMatch(local -> local.getCoordenadaX() != null && local.getCoordenadaY() != null);
        model.addAttribute("coordenadasCompletas", completas);

        List<PontoDesenho> desenho = new ArrayList<>();
        if (completas) {
            for (int i = 0; i < resultado.locais().size(); i++) {
                var local = resultado.locais().get(i);
                if (i > 0) {
                    var anterior = resultado.locais().get(i - 1);
                    caminhoRepository.buscarPorOrigemDestino(anterior.getId(), local.getId()).ifPresent(caminho ->
                            pontoRepository.listarPorCaminho(caminho.getId()).forEach(p ->
                                    desenho.add(new PontoDesenho(p.x(), p.y(), "Corredor", "intermediario"))));
                }
                desenho.add(new PontoDesenho(local.getCoordenadaX(), local.getCoordenadaY(), local.getNome(),
                        i == 0 ? "inicio" : (i == resultado.locais().size() - 1 ? "fim" : "local")));
            }
        }
        model.addAttribute("pontosDesenho", desenho);
        return "rota";
    }

    public record PontoDesenho(Double x, Double y, String nome, String tipo) {}
}
