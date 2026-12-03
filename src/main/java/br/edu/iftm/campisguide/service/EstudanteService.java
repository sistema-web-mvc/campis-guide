package br.edu.iftm.campisguide.service;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import br.edu.iftm.campisguide.model.Estudante;
import br.edu.iftm.campisguide.repository.EstudanteRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class EstudanteService {

    private final EstudanteRepository estudanteRepository;

    public List<Estudante> listar(String busca, String ordenarPor, String direcao) {
        return estudanteRepository.buscarComFiltroEOrdenacao(busca, ordenarPor, direcao);
    }

    public Estudante buscarPorIdOuFalhar(Long id) {
        return estudanteRepository.buscarPorId(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Estudante com ID " + id + " não foi encontrado no sistema."
                ));
    }

    public void salvar(Estudante estudante) {
        validarDuplicidade(estudante);

        if (estudante.getId() == null) {
            estudanteRepository.salvar(estudante);
        } else {
            buscarPorIdOuFalhar(estudante.getId());
            estudanteRepository.atualizar(estudante);
        }
    }

    private void validarDuplicidade(Estudante estudante) {
        estudanteRepository.buscarPorEmail(estudante.getEmail())
                .filter(existente -> !existente.getId().equals(estudante.getId()))
                .ifPresent(existente -> {
                    throw new IllegalArgumentException("email:Já existe um estudante cadastrado com este e-mail.");
                });

        estudanteRepository.buscarPorMatricula(estudante.getMatricula())
                .filter(existente -> !existente.getId().equals(estudante.getId()))
                .ifPresent(existente -> {
                    throw new IllegalArgumentException("matricula:Já existe um estudante cadastrado com esta matrícula.");
                });
    }

    public void excluir(Long id) {
        buscarPorIdOuFalhar(id);
        estudanteRepository.excluirPorId(id);
    }
}