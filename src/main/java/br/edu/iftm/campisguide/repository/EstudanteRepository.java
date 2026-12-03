package br.edu.iftm.campisguide.repository;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import br.edu.iftm.campisguide.model.Estudante;
import lombok.RequiredArgsConstructor;

@Repository
@RequiredArgsConstructor
public class EstudanteRepository {

    private final JdbcTemplate jdbcTemplate;

    private static final Map<String, String> COLUNAS_ORDENACAO = Map.of(
            "id", "id",
            "nome", "nome",
            "matricula", "matricula",
            "email", "email",
            "curso", "curso");

    private static final Set<String> DIRECOES_PERMITIDAS = Set.of("ASC", "DESC");

    private final RowMapper<Estudante> rowMapper = (rs, rowNum) -> new Estudante(
            rs.getLong("id"),
            rs.getString("nome"),
            rs.getString("matricula"),
            rs.getString("email"),
            rs.getString("senha"),
            rs.getString("curso"));

    public List<Estudante> buscarComFiltroEOrdenacao(String busca, String ordenarPor, String direcao) {
        String colunaSegura = COLUNAS_ORDENACAO.getOrDefault(
                ordenarPor != null ? ordenarPor.toLowerCase() : "nome", "nome");
        String direcaoSegura = (direcao != null && DIRECOES_PERMITIDAS.contains(direcao.toUpperCase()))
                ? direcao.toUpperCase()
                : "ASC";

        if (busca == null || busca.isBlank()) {
            String sql = "SELECT id, nome, matricula, email, senha, curso FROM estudante ORDER BY "
                    + colunaSegura + " " + direcaoSegura;
            return jdbcTemplate.query(sql, rowMapper);
        }

        String termo = "%" + busca.trim() + "%";
        String sql = "SELECT id, nome, matricula, email, senha, curso FROM estudante "
                + "WHERE LOWER(nome) LIKE LOWER(?) OR matricula LIKE ? "
                + "ORDER BY " + colunaSegura + " " + direcaoSegura;

        return jdbcTemplate.query(sql, rowMapper, termo, termo);
    }

    public Optional<Estudante> buscarPorId(Long id) {
        String sql = "SELECT id, nome, matricula, email, senha, curso FROM estudante WHERE id = ?";
        return jdbcTemplate.query(sql, rowMapper, id).stream().findFirst();
    }

    public Optional<Estudante> buscarPorEmail(String email) {
        String sql = "SELECT id, nome, matricula, email, senha, curso FROM estudante WHERE email = ?";
        return jdbcTemplate.query(sql, rowMapper, email).stream().findFirst();
    }

    public void salvar(Estudante estudante) {
        String sql = "INSERT INTO estudante (nome, matricula, email, senha, curso) VALUES (?, ?, ?, ?, ?)";
        jdbcTemplate.update(sql,
                estudante.getNome(),
                estudante.getMatricula(),
                estudante.getEmail(),
                estudante.getSenha(),
                estudante.getCurso());
    }

    public void atualizar(Estudante estudante) {
        String sql = "UPDATE estudante SET nome = ?, matricula = ?, email = ?, senha = ?, curso = ? WHERE id = ?";
        jdbcTemplate.update(sql,
                estudante.getNome(),
                estudante.getMatricula(),
                estudante.getEmail(),
                estudante.getSenha(),
                estudante.getCurso(),
                estudante.getId());
    }

    public void excluirPorId(Long id) {
        String sql = "DELETE FROM estudante WHERE id = ?";
        jdbcTemplate.update(sql, id);
    }

    public Optional<Estudante> buscarPorMatricula(String matricula) {
        if (matricula == null) {
            return Optional.empty();
        }
        String sql = "SELECT id, nome, matricula, email, senha, curso FROM estudante "
                   + "WHERE TRIM(matricula) = TRIM(?)";
        return jdbcTemplate.query(sql, rowMapper, matricula).stream().findFirst();
    }
}