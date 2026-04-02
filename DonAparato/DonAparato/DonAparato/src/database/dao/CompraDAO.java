package database.dao;

import database.Conexion;
import modelo.Compra;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class CompraDAO {

    public void insertar(Compra c, int idUsuario) throws SQLException {
        Connection con = Conexion.obtenerConexion();
        if (con == null) throw new SQLException("No se pudo obtener la conexión");
        String sqlCompra = "INSERT INTO compras (id_usuario, producto, valor_unitario, cantidad, total, descuento, total_final) VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (PreparedStatement psCompra = con.prepareStatement(sqlCompra)) {
            psCompra.setInt(1, idUsuario);
            psCompra.setString(2, c.getProducto());
            psCompra.setDouble(3, c.getValorUnitario());
            psCompra.setInt(4, c.getCantidad());
            psCompra.setDouble(5, c.getTotal());
            psCompra.setDouble(6, c.getDescuento());
            psCompra.setDouble(7, c.getTotalFinal());
            psCompra.executeUpdate();
        } finally {
            try { con.close(); } catch (SQLException ignored) {}
        }
    }
}
