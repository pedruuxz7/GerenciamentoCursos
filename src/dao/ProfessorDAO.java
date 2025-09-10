package dao;

import model.Professor;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProfessorDAO {
    private Connection conn;

    public ProfessorDAO(Connection conn) { this.conn = conn; }

    public void cadastrar(Professor prof) throws SQLException {
        String sql = "INSERT INTO Professor (nome, email) VALUES (?, ?)";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, prof.getNome());
            stmt.setString(2, prof.getEmail());
            stmt.executeUpdate();
        }
    }

    public List<Professor> listar() throws SQLException {
        List<Professor> lista = new ArrayList<>();
        String sql = "SELECT * FROM Professor";
        try (Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                lista.add(new Professor(
                        rs.getInt("id"),
                        rs.getString("nome"),
                        rs.getString("email")
                ));
            }
        }
        return lista;
    }
}
