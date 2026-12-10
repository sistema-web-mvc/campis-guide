package br.edu.iftm.campisguide.controller;

import br.edu.iftm.campisguide.repository.LocalRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
public class LocalCoordenadaController {
    public LocalCoordenadaController(LocalRepository localRepository) {
        this.localRepository = localRepository;
    }

    private final LocalRepository localRepository;

    @PostMapping("/api/locais/{id}/coordenadas")
    public ResponseEntity<?> salvar(@PathVariable Long id, @RequestBody Map<String, Double> dados) {
        Double x = dados.get("x");
        Double y = dados.get("y");
        if (x == null || y == null || x < 0 || x > 100 || y < 0 || y > 100) {
            return ResponseEntity.badRequest().body(Map.of("mensagem", "Coordenadas inválidas."));
        }
        int alterados = localRepository.atualizarCoordenadas(id, x, y);
        if (alterados == 0) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(Map.of("mensagem", "Ponto salvo na planta."));
    }
}
