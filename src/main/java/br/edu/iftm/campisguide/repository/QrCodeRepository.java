package br.edu.iftm.campisguide.repository;

import br.edu.iftm.campisguide.model.QrCode;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public class QrCodeRepository {
    public QrCodeRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    private final JdbcTemplate jdbcTemplate;

    public List<QrCode> listarTodos() {
        String sql = "SELECT q.id, q.codigo, l.id AS local_id, l.nome AS nome_local " +
                "FROM qrcode q JOIN local l ON l.id = q.local_id ORDER BY l.nome";
        return jdbcTemplate.query(sql, (rs, row) -> new QrCode(
                rs.getLong("id"), rs.getString("codigo"), rs.getLong("local_id"), rs.getString("nome_local")));
    }

    public Optional<QrCode> buscarPorCodigo(String codigo) {
        String sql = "SELECT q.id, q.codigo, l.id AS local_id, l.nome AS nome_local " +
                "FROM qrcode q JOIN local l ON l.id = q.local_id WHERE q.codigo = ?";
        return jdbcTemplate.query(sql, (rs, row) -> new QrCode(
                rs.getLong("id"), rs.getString("codigo"), rs.getLong("local_id"), rs.getString("nome_local")), codigo)
                .stream().findFirst();
    }
}
