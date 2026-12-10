package br.edu.iftm.campisguide.service;

import br.edu.iftm.campisguide.model.Caminho;
import br.edu.iftm.campisguide.model.Local;
import br.edu.iftm.campisguide.repository.CaminhoRepository;
import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class RotaService {
    public RotaService(CaminhoRepository caminhoRepository, LocalService localService) {
        this.caminhoRepository = caminhoRepository;
        this.localService = localService;
    }

    private final CaminhoRepository caminhoRepository;
    private final LocalService localService;

    public ResultadoRota calcular(Long origemId, Long destinoId) {
        Local origem = localService.buscarPorId(origemId);
        Local destino = localService.buscarPorId(destinoId);
        List<Caminho> caminhos = caminhoRepository.listarTodos();

        Map<Long, List<Caminho>> grafo = new HashMap<>();
        for (Caminho caminho : caminhos) {
            grafo.computeIfAbsent(caminho.getOrigem(), k -> new ArrayList<>()).add(caminho);
        }

        Map<Long, Integer> distancias = new HashMap<>();
        Map<Long, Long> anteriores = new HashMap<>();
        Set<Long> visitados = new HashSet<>();
        PriorityQueue<No> fila = new PriorityQueue<>(Comparator.comparingInt(No::distancia));
        distancias.put(origemId, 0);
        fila.add(new No(origemId, 0));

        while (!fila.isEmpty()) {
            No atual = fila.poll();
            if (!visitados.add(atual.id())) continue;
            if (atual.id().equals(destinoId)) break;

            for (Caminho aresta : grafo.getOrDefault(atual.id(), Collections.emptyList())) {
                if (aresta.getDistancia() == null || aresta.getDistancia() < 0) continue;
                int novaDistancia = atual.distancia() + aresta.getDistancia();
                if (novaDistancia < distancias.getOrDefault(aresta.getDestino(), Integer.MAX_VALUE)) {
                    distancias.put(aresta.getDestino(), novaDistancia);
                    anteriores.put(aresta.getDestino(), atual.id());
                    fila.add(new No(aresta.getDestino(), novaDistancia));
                }
            }
        }

        if (!distancias.containsKey(destinoId)) {
            return new ResultadoRota(origem, destino, List.of(), null);
        }

        LinkedList<Local> rota = new LinkedList<>();
        Long passo = destinoId;
        while (passo != null) {
            rota.addFirst(localService.buscarPorId(passo));
            passo = anteriores.get(passo);
        }
        return new ResultadoRota(origem, destino, rota, distancias.get(destinoId));
    }

    private record No(Long id, int distancia) {}

    public record ResultadoRota(Local origem, Local destino, List<Local> locais, Integer distanciaTotal) {
        public boolean encontrada() { return !locais.isEmpty(); }
    }
}
