package dao;

import model.Matricula;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MatriculaDAO {
    private Connection conn;

    public MatriculaDAO(Connection conn) { this.conn = conn; }

    public void matricular(Matricula m) throws SQLException {
        String sql = "INSERT INTO Matricula (id_aluno, id_curso) VALUES (?, ?)";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, m.getIdAluno());
            stmt.setInt(2, m.getIdCurso());
            stmt.executeUpdate();
        }
    }

    public List<Matricula> listar() throws SQLException {
        List<Matricula> lista = new ArrayList<>();
        String sql = "SELECT * FROM Matricula";
        try (Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                lista.add(new Matricula(
                        rs.getInt("id"),
                        rs.getInt("id_aluno"),
                        rs.getInt("id_curso"),
                        rs.getTimestamp("data_matricula").toLocalDateTime()
                ));
            }
        }
        return lista;
    }

    public List<Integer> listarAlunosPorCurso(int idCurso) throws SQLException {
        List<Integer> lista = new ArrayList<>();
        String sql = "SELECT id_aluno FROM Matricula WHERE id_curso = ?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, idCurso);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    lista.add(rs.getInt("id_aluno"));
                }
            }
        }
        return lista;
    }
}
