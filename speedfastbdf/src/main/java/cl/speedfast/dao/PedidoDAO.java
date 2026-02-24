package cl.speedfast.dao;

import conexion.ConexionBD;
import modelo.Pedido;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class PedidoDAO {

    public void guardar(Pedido pedido) {

        String sql = "INSERT INTO pedido (cliente, direccion, tipo, estado) VALUES (?, ?, ?, ?)";

        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, pedido.getCliente());
            ps.setString(2, pedido.getDireccion());
            ps.setString(3, pedido.getTipo());
            ps.setString(4, pedido.getEstado());

            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}

