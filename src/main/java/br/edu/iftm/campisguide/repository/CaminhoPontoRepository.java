package br.edu.iftm.campisguide.repository;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public class CaminhoPontoRepository {
    public CaminhoPontoRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    private final JdbcTemplate jdbcTemplate;

    public List<PontoMapa> listarPorCaminho(Long caminhoId) {
        return jdbcTemplate.query(
                "SELECT coordenada_x, coordenada_y FROM caminho_ponto WHERE caminho_id = ? ORDER BY ordem",
                (rs, row) -> new PontoMapa(rs.getDouble("coordenada_x"), rs.getDouble("coordenada_y")), caminhoId);
    }

    public int substituirPontos(Long caminhoId, List<PontoMapa> pontos) {
        jdbcTemplate.update("DELETE FROM caminho_ponto WHERE caminho_id = ?", caminhoId);
        for (int i = 0; i < pontos.size(); i++) {
            PontoMapa ponto = pontos.get(i);
            jdbcTemplate.update("INSERT INTO caminho_ponto (caminho_id, ordem, coordenada_x, coordenada_y) VALUES (?, ?, ?, ?)",
                    caminhoId, i + 1, ponto.x(), ponto.y());
        }
        return pontos.size();
    }

    public record PontoMapa(double x, double y) {}
}
