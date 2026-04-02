package database.dao;

import database.Conexion;
import modelo.Usuario;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UsuarioDAO {

    public int insertar(Usuario u) throws SQLException {
        Connection con = Conexion.obtenerConexion();
        if (con == null) throw new SQLException("No se pudo obtener la conexión");
        String sqlUsuario = "INSERT INTO usuarios (nombre, apellido, edad, telefono, tipo) VALUES (?, ?, ?, ?, ?)";
        try (PreparedStatement psUsuario = con.prepareStatement(sqlUsuario, PreparedStatement.RETURN_GENERATED_KEYS)) {
            psUsuario.setString(1, u.getNombre());
            psUsuario.setString(2, u.getApellido());
            psUsuario.setInt(3, u.getEdad());
            psUsuario.setString(4, u.getTelefono());
            psUsuario.setString(5, u.getTipo().isEmpty() ? null : u.getTipo());
            psUsuario.executeUpdate();
            try (ResultSet rs = psUsuario.getGeneratedKeys()) {
                if (rs.next()) return rs.getInt(1);
            }
        } finally {
            try { con.close(); } catch (SQLException ignored) {}
        }
        return 0;
    }
}
