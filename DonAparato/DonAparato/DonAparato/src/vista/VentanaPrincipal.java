package vista;

import controlador.Controlador;
import javax.swing.*;
import java.awt.*;

public class VentanaPrincipal extends JFrame {

    // Campos del usuario
    private JTextField txtNombre, txtApellido, txtEdad, txtTelefono, txtTipo;

    // Campos del producto
    private JTextField txtProducto, txtValor, txtCantidad;

    // Botones
    private JButton btnComprar, btnMostrar, btnLimpiar;

    // Etiquetas de resultado
    private JLabel lblNombreResult, lblTipoResult, lblTotalResult;
    private JLabel lblDescuentoResult, lblFinalResult, lblResultado;

    public VentanaPrincipal() {
        setTitle("Tienda DON APARATO");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(520, 650);
        setLocationRelativeTo(null);
        setResizable(false);
        setLayout(new BorderLayout(10, 10));

        // --- Titulo ---
        JLabel lblTitulo = new JLabel("Tienda DON APARATO", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 20));
        lblTitulo.setForeground(new Color(0, 70, 127));
        lblTitulo.setBorder(BorderFactory.createEmptyBorder(15, 0, 5, 0));
        add(lblTitulo, BorderLayout.NORTH);

        // --- Formulario ---
        JPanel panelFormulario = new JPanel(new GridLayout(0, 2, 8, 8));
        panelFormulario.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(new Color(0, 70, 127)),
            "Datos del Cliente y Producto"
        ));
        panelFormulario.setBackground(Color.WHITE);

        panelFormulario.add(crearEtiqueta("Nombre:"));
        txtNombre = new JTextField();
        panelFormulario.add(txtNombre);

        panelFormulario.add(crearEtiqueta("Apellido:"));
        txtApellido = new JTextField();
        panelFormulario.add(txtApellido);

        panelFormulario.add(crearEtiqueta("Edad:"));
        txtEdad = new JTextField();
        panelFormulario.add(txtEdad);

        panelFormulario.add(crearEtiqueta("Telefono:"));
        txtTelefono = new JTextField();
        panelFormulario.add(txtTelefono);

        panelFormulario.add(crearEtiqueta("Tipo (A, B, C o vacio):"));
        txtTipo = new JTextField();
        panelFormulario.add(txtTipo);

        panelFormulario.add(crearEtiqueta("Producto:"));
        txtProducto = new JTextField();
        panelFormulario.add(txtProducto);

        panelFormulario.add(crearEtiqueta("Valor Unitario ($):"));
        txtValor = new JTextField();
        panelFormulario.add(txtValor);

        panelFormulario.add(crearEtiqueta("Cantidad:"));
        txtCantidad = new JTextField();
        panelFormulario.add(txtCantidad);

        JPanel panelCentro = new JPanel(new BorderLayout());
        panelCentro.setBorder(BorderFactory.createEmptyBorder(0, 10, 0, 10));
        panelCentro.add(panelFormulario, BorderLayout.CENTER);
        add(panelCentro, BorderLayout.CENTER);

        // --- Panel Sur: botones + resultados ---
        JPanel panelSur = new JPanel(new BorderLayout(5, 5));
        panelSur.setBorder(BorderFactory.createEmptyBorder(0, 10, 10, 10));

        // Botones
        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 8));
        btnComprar = crearBoton("Realizar Compra", new Color(0, 120, 0));
        btnMostrar = crearBoton("Mostrar Datos del Usuario", new Color(0, 70, 127));
        btnLimpiar = crearBoton("Limpiar", new Color(180, 0, 0));
        panelBotones.add(btnComprar);
        panelBotones.add(btnMostrar);
        panelBotones.add(btnLimpiar);

        // Resultados
        JPanel panelResultados = new JPanel(new GridLayout(0, 1, 3, 3));
        panelResultados.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(new Color(0, 120, 0)),
            "Resultados"
        ));
        panelResultados.setBackground(new Color(245, 255, 245));

    lblNombreResult    = new JLabel(" ");
    lblTipoResult      = new JLabel(" ");
    lblTotalResult     = new JLabel(" ");
    lblDescuentoResult = new JLabel(" ");
    lblFinalResult     = new JLabel(" ");
    lblResultado       = new JLabel(" ");
    lblResultado.setForeground(Color.RED);

    // Ocultar resultados al iniciar; se mostrarán cuando el usuario pulse un botón
    lblNombreResult.setVisible(false);
    lblTipoResult.setVisible(false);
    lblTotalResult.setVisible(false);
    lblDescuentoResult.setVisible(false);
    lblFinalResult.setVisible(false);
    lblResultado.setVisible(false);

        panelResultados.add(lblNombreResult);
        panelResultados.add(lblTipoResult);
        panelResultados.add(lblTotalResult);
        panelResultados.add(lblDescuentoResult);
        panelResultados.add(lblFinalResult);
        panelResultados.add(lblResultado);

        panelSur.add(panelBotones, BorderLayout.NORTH);
        panelSur.add(panelResultados, BorderLayout.CENTER);
        add(panelSur, BorderLayout.SOUTH);

        // Conectar controlador
        new Controlador(this);
    }

    private JLabel crearEtiqueta(String texto) {
        JLabel lbl = new JLabel(texto);
        lbl.setFont(new Font("Arial", Font.PLAIN, 12));
        return lbl;
    }

    private JButton crearBoton(String texto, Color color) {
        JButton btn = new JButton(texto);
        btn.setBackground(color);
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Arial", Font.BOLD, 12));
        btn.setFocusPainted(false);
        return btn;
    }

    // --- Getters ---
    public JTextField getTxtNombre()   { return txtNombre; }
    public JTextField getTxtApellido() { return txtApellido; }
    public JTextField getTxtEdad()     { return txtEdad; }
    public JTextField getTxtTelefono() { return txtTelefono; }
    public JTextField getTxtTipo()     { return txtTipo; }
    public JTextField getTxtProducto() { return txtProducto; }
    public JTextField getTxtValor()    { return txtValor; }
    public JTextField getTxtCantidad() { return txtCantidad; }

    public JButton getBtnComprar() { return btnComprar; }
    public JButton getBtnMostrar() { return btnMostrar; }
    public JButton getBtnLimpiar() { return btnLimpiar; }

    public JLabel getLblNombreResult()    { return lblNombreResult; }
    public JLabel getLblTipoResult()      { return lblTipoResult; }
    public JLabel getLblTotalResult()     { return lblTotalResult; }
    public JLabel getLblDescuentoResult() { return lblDescuentoResult; }
    public JLabel getLblFinalResult()     { return lblFinalResult; }
    public JLabel getLblResultado()       { return lblResultado; }
}
