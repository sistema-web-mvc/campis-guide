package br.edu.iftm.campisguide.service;

import br.edu.iftm.campisguide.model.Local;
import br.edu.iftm.campisguide.repository.LocalRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class LocalService {
    public LocalService(LocalRepository localRepository) {
        this.localRepository = localRepository;
    }

    private final LocalRepository localRepository;
    public List<Local> listarTodos() { return localRepository.listarTodos(); }
    public Local buscarPorId(Long id) {
        return localRepository.buscarPorId(id)
                .orElseThrow(() -> new IllegalArgumentException("Local não encontrado: " + id));
    }
}
