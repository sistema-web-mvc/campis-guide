package br.edu.iftm.campisguide.controller;

import br.edu.iftm.campisguide.repository.CaminhoPontoRepository;
import br.edu.iftm.campisguide.repository.CaminhoRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@Controller
public class CaminhoPontoController {
    public CaminhoPontoController(CaminhoRepository caminhoRepository, CaminhoPontoRepository pontoRepository) {
        this.caminhoRepository = caminhoRepository;
        this.pontoRepository = pontoRepository;
    }

    private final CaminhoRepository caminhoRepository;
    private final CaminhoPontoRepository pontoRepository;

    @GetMapping("/configurar-corredores")
    public String configurar(Model model) {
        model.addAttribute("caminhos", caminhoRepository.listarComNomes());
        return "configurar-corredores";
    }

    @GetMapping("/api/caminhos/{id}/pontos")
    @ResponseBody
    public ResponseEntity<?> listar(@PathVariable Long id) {
        if (caminhoRepository.buscarPorId(id).isEmpty()) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(pontoRepository.listarPorCaminho(id));
    }

    @PostMapping("/api/caminhos/{id}/pontos")
    @ResponseBody
    public ResponseEntity<?> salvar(@PathVariable Long id, @RequestBody List<Map<String, Double>> dados) {
        if (caminhoRepository.buscarPorId(id).isEmpty()) return ResponseEntity.notFound().build();
        if (dados.size() > 100) return ResponseEntity.badRequest().body(Map.of("mensagem", "Use no máximo 100 pontos."));
        List<CaminhoPontoRepository.PontoMapa> pontos = dados.stream().map(p -> {
            Double x = p.get("x"), y = p.get("y");
            if (x == null || y == null || x < 0 || x > 100 || y < 0 || y > 100)
                throw new IllegalArgumentException("Coordenada inválida.");
            return new CaminhoPontoRepository.PontoMapa(x, y);
        }).toList();
        pontoRepository.substituirPontos(id, pontos);
        return ResponseEntity.ok(Map.of("mensagem", pontos.size() + " pontos do corredor salvos."));
    }
}
