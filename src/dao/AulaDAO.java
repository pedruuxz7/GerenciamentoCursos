package dao;

import model.Aula;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AulaDAO {
    private Connection conn;

    public AulaDAO(Connection conn) { this.conn = conn; }

    public void registrar(Aula aula) throws SQLException {
        String sql = "INSERT INTO Aula (id_curso, id_professor, data_hora, topico) VALUES (?, ?, ?, ?)";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, aula.getIdCurso());
            stmt.setInt(2, aula.getIdProfessor());
            stmt.setTimestamp(3, Timestamp.valueOf(aula.getDataHora()));
            stmt.setString(4, aula.getTopico());
            stmt.executeUpdate();
        }
    }

    public List<Aula> listar() throws SQLException {
        List<Aula> lista = new ArrayList<>();
        String sql = "SELECT * FROM Aula";
        try (Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                lista.add(new Aula(
                        rs.getInt("id"),
                        rs.getInt("id_curso"),
                        rs.getInt("id_professor"),
                        rs.getTimestamp("data_hora").toLocalDateTime(),
                        rs.getString("topico")
                ));
            }
        }
        return lista;
    }
}
