package br.edu.iftm.campisguide.repository;

import br.edu.iftm.campisguide.model.Caminho;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public class CaminhoRepository {
    public CaminhoRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    private final JdbcTemplate jdbcTemplate;

    public List<Caminho> listarTodos() {
        String sql = "SELECT id, origem, destino, distancia FROM caminho";
        return jdbcTemplate.query(sql, (rs, row) -> new Caminho(
                rs.getLong("id"), rs.getLong("origem"), rs.getLong("destino"), rs.getInt("distancia")));
    }

    public List<CaminhoComNomes> listarComNomes() {
        String sql = "SELECT c.id, c.origem, c.destino, o.nome AS nome_origem, d.nome AS nome_destino " +
                "FROM caminho c JOIN local o ON o.id = c.origem JOIN local d ON d.id = c.destino ORDER BY c.id";
        return jdbcTemplate.query(sql, (rs, row) -> new CaminhoComNomes(rs.getLong("id"),
                rs.getString("nome_origem"), rs.getString("nome_destino")));
    }

    public Optional<Caminho> buscarPorId(Long id) {
        return jdbcTemplate.query("SELECT id, origem, destino, distancia FROM caminho WHERE id = ?",
                (rs, row) -> new Caminho(rs.getLong("id"), rs.getLong("origem"), rs.getLong("destino"), rs.getInt("distancia")), id)
                .stream().findFirst();
    }

    public Optional<Caminho> buscarPorOrigemDestino(Long origem, Long destino) {
        return jdbcTemplate.query("SELECT id, origem, destino, distancia FROM caminho WHERE origem = ? AND destino = ?",
                (rs, row) -> new Caminho(rs.getLong("id"), rs.getLong("origem"), rs.getLong("destino"), rs.getInt("distancia")), origem, destino)
                .stream().findFirst();
    }

    public record CaminhoComNomes(Long id, String origem, String destino) {}
}
