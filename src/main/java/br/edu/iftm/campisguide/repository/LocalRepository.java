package br.edu.iftm.campisguide.repository;

import br.edu.iftm.campisguide.model.Local;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public class LocalRepository {
    public LocalRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    private final JdbcTemplate jdbcTemplate;

    private Local mapear(java.sql.ResultSet rs) throws java.sql.SQLException {
        Local local = new Local(rs.getLong("id"), rs.getString("nome"), rs.getString("tipo"), rs.getInt("andar"));
        local.setCoordenadaX((Double) rs.getObject("coordenada_x"));
        local.setCoordenadaY((Double) rs.getObject("coordenada_y"));
        return local;
    }

    public List<Local> listarTodos() {
        String sql = "SELECT id, nome, tipo, andar, coordenada_x, coordenada_y FROM local ORDER BY nome";
        return jdbcTemplate.query(sql, (rs, row) -> mapear(rs));
    }

    public int atualizarCoordenadas(Long id, double x, double y) {
        String sql = "UPDATE local SET coordenada_x = ?, coordenada_y = ? WHERE id = ?";
        return jdbcTemplate.update(sql, x, y, id);
    }

    public Optional<Local> buscarPorId(Long id) {
        String sql = "SELECT id, nome, tipo, andar, coordenada_x, coordenada_y FROM local WHERE id = ?";
        return jdbcTemplate.query(sql, (rs, row) -> mapear(rs), id).stream().findFirst();
    }
}
