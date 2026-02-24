package cl.speedfast.vista;

import javax.swing.*;
import java.awt.*;

public class VentanaPrincipal extends JFrame {

    private JTextField txtCliente, txtDireccion;
    private JComboBox<String> cmbTipo;
    private JButton btnGuardar;

    public VentanaPrincipal() {

        setTitle("SpeedFast - Gestión de Pedidos");
        setSize(400, 300);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        txtCliente = new JTextField(15);
        txtDireccion = new JTextField(15);
        cmbTipo = new JComboBox<>(new String[]{"Comida", "Encomienda", "Compra Express"});
        btnGuardar = new JButton("Guardar Pedido");

        setLayout(new GridLayout(5, 2));

        add(new JLabel("Cliente:"));
        add(txtCliente);
        add(new JLabel("Dirección:"));
        add(txtDireccion);
        add(new JLabel("Tipo:"));
        add(cmbTipo);
        add(new JLabel(""));
        add(btnGuardar);

        btnGuardar.addActionListener(e -> guardarPedido());
    }

    private void guardarPedido() {

        Pedido pedido = new Pedido(
                txtCliente.getText(),
                txtDireccion.getText(),
                cmbTipo.getSelectedItem().toString(),
                "Pendiente"
        );

        new PedidoDAO().guardar(pedido);

        JOptionPane.showMessageDialog(this, "Pedido guardado correctamente");
    }
}
