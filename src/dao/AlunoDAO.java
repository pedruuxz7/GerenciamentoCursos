package dao;

import model.Aluno;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AlunoDAO {
    private Connection conn;

    public AlunoDAO(Connection conn) { this.conn = conn; }

    public void cadastrar(Aluno aluno) throws SQLException {
        String sql = "INSERT INTO Aluno (nome, email, telefone) VALUES (?, ?, ?)";
        PreparedStatement stmt = conn.prepareStatement(sql);
        stmt.setString(1, aluno.getNome());
        stmt.setString(2, aluno.getEmail());
        stmt.setString(3, aluno.getTelefone());
        stmt.executeUpdate();
        stmt.close();
    }

    public List<Aluno> listar() throws SQLException {
        List<Aluno> lista = new ArrayList<>();
        Statement stmt = conn.createStatement();
        ResultSet rs = stmt.executeQuery("SELECT * FROM Aluno");
        while (rs.next()) {
            lista.add(new Aluno(
                rs.getInt("id"),
                rs.getString("nome"),
                rs.getString("email"),
                rs.getString("telefone")
            ));
        }
        rs.close();
        stmt.close();
        return lista;
    }
}
