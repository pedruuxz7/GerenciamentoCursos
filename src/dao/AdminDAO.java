package dao;

import java.sql.*;

public class AdminDAO {
    private Connection conn;

    public AdminDAO(Connection conn) {
        this.conn = conn;
    }

    public boolean login(String usuario, String senha) throws SQLException {
        String sql = "SELECT * FROM Administrador WHERE usuario = ? AND senha = ?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, usuario);
            stmt.setString(2, senha);
            try (ResultSet rs = stmt.executeQuery()) {
                return rs.next(); // se encontrou, retorna true
            }
        }
    }
}
