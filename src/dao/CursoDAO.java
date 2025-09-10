package dao;

import model.Curso;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CursoDAO {
    private Connection conn;

    public CursoDAO(Connection conn) { this.conn = conn; }

    public void cadastrar(Curso curso) throws SQLException {
        String sql = "INSERT INTO Curso (nome, duracao) VALUES (?, ?)";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, curso.getNome());
            stmt.setInt(2, curso.getDuracao());
            stmt.executeUpdate();
        }
    }

    public List<Curso> listar() throws SQLException {
        List<Curso> lista = new ArrayList<>();
        String sql = "SELECT * FROM Curso";
        try (Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                lista.add(new Curso(
                        rs.getInt("id"),
                        rs.getString("nome"),
                        rs.getInt("duracao")
                ));
            }
        }
        return lista;
    }
}
