package controlador;

import database.Conexion;
import database.dao.CompraDAO;
import database.dao.UsuarioDAO;
import modelo.Compra;
import modelo.Usuario;
import vista.VentanaPrincipal;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Controlador implements ActionListener {

    private VentanaPrincipal vista;
    private Usuario usuario;
    private Compra compra;

    public Controlador(VentanaPrincipal vista) {
        this.vista = vista;
        this.vista.getBtnComprar().addActionListener(this);
        this.vista.getBtnMostrar().addActionListener(this);
        this.vista.getBtnLimpiar().addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == vista.getBtnComprar()) {
            realizarCompra();
        } else if (e.getSource() == vista.getBtnMostrar()) {
            mostrarDatos();
        } else if (e.getSource() == vista.getBtnLimpiar()) {
            limpiar();
        }
    }

    // ---------------------------------------------------------------
    // BOTON: Realizar Compra
    // ---------------------------------------------------------------
    private void realizarCompra() {
        String nombre    = vista.getTxtNombre().getText().trim();
        String apellido  = vista.getTxtApellido().getText().trim();
        String edadStr   = vista.getTxtEdad().getText().trim();
        String telefono  = vista.getTxtTelefono().getText().trim();
        String tipo      = vista.getTxtTipo().getText().trim().toUpperCase();
        String producto  = vista.getTxtProducto().getText().trim();
        String valorStr  = vista.getTxtValor().getText().trim();
        String cantidStr = vista.getTxtCantidad().getText().trim();

        // Validar campos obligatorios (tipo puede estar vacio)
        if (nombre.isEmpty() || apellido.isEmpty() || edadStr.isEmpty() ||
            telefono.isEmpty() || producto.isEmpty() || valorStr.isEmpty() || cantidStr.isEmpty()) {
            vista.getLblResultado().setText("Por favor complete todos los campos obligatorios.");
            return;
        }

        try {
            int edad     = Integer.parseInt(edadStr);
            double valor = Double.parseDouble(valorStr);
            int cantidad = Integer.parseInt(cantidStr);

            usuario = new Usuario(nombre, apellido, edad, telefono, tipo);
            compra  = new Compra(producto, valor, cantidad);
            compra.calcularDescuento(tipo);

        String descuentoTexto = compra.getDescuento() == 0
            ? "No se le realiza descuento"
            : "$ " + String.format("%.2f", compra.getDescuento());

        // Mostrar y rellenar etiquetas de resultado
        vista.getLblNombreResult().setText("Cliente: " + nombre + " " + apellido);
        vista.getLblTipoResult().setText("Tipo: " + (tipo.isEmpty() ? "Sin tipo asignado" : tipo));
        vista.getLblTotalResult().setText("Precio total de la compra: $ " + String.format("%.2f", compra.getTotal()));
        vista.getLblDescuentoResult().setText("Descuento: " + descuentoTexto);
        vista.getLblFinalResult().setText("Precio real a pagar: $ " + String.format("%.2f", compra.getTotalFinal()));

        vista.getLblNombreResult().setVisible(true);
        vista.getLblTipoResult().setVisible(true);
        vista.getLblTotalResult().setVisible(true);
        vista.getLblDescuentoResult().setVisible(true);
        vista.getLblFinalResult().setVisible(true);
        vista.getLblResultado().setVisible(false);

        guardarEnBaseDeDatos(usuario, compra);

        } catch (NumberFormatException ex) {
            vista.getLblResultado().setText("Error: Edad, valor y cantidad deben ser numeros validos.");
        }
    }

    // ---------------------------------------------------------------
    // Guardar en MySQL
    // ---------------------------------------------------------------
    private void guardarEnBaseDeDatos(Usuario u, Compra c) {
        try {
            UsuarioDAO usuarioDAO = new UsuarioDAO();
            CompraDAO compraDAO = new CompraDAO();
            int idUsuario = usuarioDAO.insertar(u);
            compraDAO.insertar(c, idUsuario);
            vista.getLblResultado().setText("Compra registrada correctamente en la base de datos.");
        } catch (SQLException ex) {
            vista.getLblResultado().setText("Error al guardar en BD: " + ex.getMessage());
        }
    }

    // ---------------------------------------------------------------
    // BOTON: Mostrar Datos del Usuario
    // ---------------------------------------------------------------
    private void mostrarDatos() {
        String nombre   = vista.getTxtNombre().getText().trim();
        String apellido = vista.getTxtApellido().getText().trim();
        String edad     = vista.getTxtEdad().getText().trim();
        String telefono = vista.getTxtTelefono().getText().trim();
        String tipo     = vista.getTxtTipo().getText().trim();

        if (nombre.isEmpty() && apellido.isEmpty() && edad.isEmpty() && telefono.isEmpty()) {
            vista.getLblResultado().setText("Los campos se encuentran vacios.");
            vista.getLblResultado().setVisible(true);
            return;
        }

        // Mostrar datos del usuario en etiquetas dedicadas
        vista.getLblNombreResult().setText("Nombre completo: " + nombre + " " + apellido);
        vista.getLblTipoResult().setText("Edad: " + edad);
        vista.getLblTotalResult().setText("Telefono: " + telefono);
        vista.getLblDescuentoResult().setText("Tipo: " + (tipo.isEmpty() ? "Sin tipo asignado" : tipo));
        vista.getLblFinalResult().setText("");

        vista.getLblNombreResult().setVisible(true);
        vista.getLblTipoResult().setVisible(true);
        vista.getLblTotalResult().setVisible(true);
        vista.getLblDescuentoResult().setVisible(true);
        vista.getLblFinalResult().setVisible(false);
        vista.getLblResultado().setText("");
        vista.getLblResultado().setVisible(false);
    }

    // ---------------------------------------------------------------
    // BOTON: Limpiar
    // ---------------------------------------------------------------
    private void limpiar() {
        vista.getTxtNombre().setText("");
        vista.getTxtApellido().setText("");
        vista.getTxtEdad().setText("");
        vista.getTxtTelefono().setText("");
        vista.getTxtTipo().setText("");
        vista.getTxtProducto().setText("");
        vista.getTxtValor().setText("");
        vista.getTxtCantidad().setText("");
        vista.getLblNombreResult().setText(" ");
        vista.getLblTipoResult().setText(" ");
        vista.getLblTotalResult().setText(" ");
        vista.getLblDescuentoResult().setText(" ");
        vista.getLblFinalResult().setText(" ");
        vista.getLblResultado().setText(" ");

        // Ocultar las etiquetas de resultado
        vista.getLblNombreResult().setVisible(false);
        vista.getLblTipoResult().setVisible(false);
        vista.getLblTotalResult().setVisible(false);
        vista.getLblDescuentoResult().setVisible(false);
        vista.getLblFinalResult().setVisible(false);
        vista.getLblResultado().setVisible(false);
    }
}
