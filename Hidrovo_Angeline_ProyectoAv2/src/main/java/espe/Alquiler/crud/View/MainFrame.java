package espe.Alquiler.crud.View;

import espe.Alquiler.crud.Persistence.ConexionMongo;
import espe.Alquiler.crud.model.Agencia;
import espe.Alquiler.crud.model.Alquiler;
import espe.Alquiler.crud.model.Vehiculo;

import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame {
    private Agencia agencia;

    // Componentes de la interfaz
    private JPanel MainPanel; // AGREGAR ESTO
    private JTextField cliente;
    private JTextField txtDocumentoCliente;
    private JComboBox<String> cmbVehiculos;
    private JTextField diasText;
    private JTextArea txtResultado;
    private JButton btnRegistrar;
    private JButton btnLimpiar;
    private JButton btnEstadisticas; // NUEVO

    public MainFrame() {
        agencia = new Agencia();
        initComponents();
        setTitle("DevRental - Sistema de Alquiler de Vehículos");
        setSize(500, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
    }

    private void initComponents() {
        // Panel principal con BorderLayout
        JPanel panelPrincipal = new JPanel(new BorderLayout(10, 10));
        panelPrincipal.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Panel del formulario
        JPanel panelFormulario = new JPanel(new GridBagLayout());
        panelFormulario.setBorder(BorderFactory.createTitledBorder("Registro de Alquiler"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Nombre del cliente
        gbc.gridx = 0; gbc.gridy = 0;
        panelFormulario.add(new JLabel("Nombre del Cliente:"), gbc);
        gbc.gridx = 1;
        cliente = new JTextField(20);
        panelFormulario.add(cliente, gbc);

        // Documento del cliente
        gbc.gridx = 0; gbc.gridy = 1;
        panelFormulario.add(new JLabel("Documento:"), gbc);
        gbc.gridx = 1;
        txtDocumentoCliente = new JTextField(20);
        panelFormulario.add(txtDocumentoCliente, gbc);

        // Vehículo
        gbc.gridx = 0; gbc.gridy = 2;
        panelFormulario.add(new JLabel("Vehículo:"), gbc);
        gbc.gridx = 1;
        DefaultComboBoxModel<String> modelo = new DefaultComboBoxModel<>();
        agencia.getPlacasVehiculos().forEach(modelo::addElement); // LAMBDA
        cmbVehiculos = new JComboBox<>(modelo);
        panelFormulario.add(cmbVehiculos, gbc);

        // Días de alquiler
        gbc.gridx = 0; gbc.gridy = 3;
        panelFormulario.add(new JLabel("Días de Alquiler:"), gbc);
        gbc.gridx = 1;
        diasText = new JTextField(10);
        panelFormulario.add(diasText, gbc);

        // Panel de botones
        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        btnRegistrar = new JButton("Registrar Alquiler");
        btnLimpiar = new JButton("Limpiar Formulario");
        btnEstadisticas = new JButton("Ver Estadísticas"); // NUEVO

        panelBotones.add(btnRegistrar);
        panelBotones.add(btnLimpiar);
        panelBotones.add(btnEstadisticas); // NUEVO

        // Área de resultados
        txtResultado = new JTextArea(8, 40);
        txtResultado.setEditable(false);
        txtResultado.setLineWrap(true);
        txtResultado.setWrapStyleWord(true);
        JScrollPane scrollResultado = new JScrollPane(txtResultado);
        scrollResultado.setBorder(BorderFactory.createTitledBorder("Resultados"));

        // Ensamblar
        panelPrincipal.add(panelFormulario, BorderLayout.NORTH);
        panelPrincipal.add(panelBotones, BorderLayout.CENTER);
        panelPrincipal.add(scrollResultado, BorderLayout.SOUTH);
        add(panelPrincipal);

        // Configurar eventos
        configurarEventos();
    }

    private void configurarEventos() {
        btnRegistrar.addActionListener(e -> registrarAlquiler());
        btnLimpiar.addActionListener(e -> limpiarFormulario()); // NUEVO
        btnEstadisticas.addActionListener(e -> mostrarEstadisticas()); // NUEVO
    }

    private void registrarAlquiler() {
        try {
            // VALIDACIÓN
            String nombre = cliente.getText().trim();
            String documento = txtDocumentoCliente.getText().trim();
            String diasTexto = diasText.getText().trim();

            if (nombre.isEmpty()) throw new IllegalArgumentException("Nombre obligatorio");
            if (documento.isEmpty()) throw new IllegalArgumentException("Documento obligatorio");
            if (diasTexto.isEmpty()) throw new IllegalArgumentException("Días obligatorios");

            int dias = Integer.parseInt(diasTexto);
            if (dias <= 0) throw new IllegalArgumentException("Días deben ser > 0");

            // Obtener vehículo
            int selectedIndex = cmbVehiculos.getSelectedIndex();
            Vehiculo vehiculo = agencia.getVehiculoPorIndice(selectedIndex);
            if (vehiculo == null) throw new IllegalArgumentException("Seleccione un vehículo");

            // Registrar alquiler
            Alquiler alquiler = agencia.registrarAlquiler(nombre, documento,
                    vehiculo.getPlaca(), dias);

            // Mostrar resultado
            txtResultado.setText("✅ ALQUILER REGISTRADO EXITOSAMENTE\n\n");
            txtResultado.append("ID: " + alquiler.getId() + "\n");
            txtResultado.append("Cliente: " + alquiler.getClienteNombre() + "\n");
            txtResultado.append("Documento: " + alquiler.getClienteDocumento() + "\n");
            txtResultado.append("Vehículo: " + vehiculo.getInfoDetallada() + "\n");
            txtResultado.append("Días: " + alquiler.getDias() + "\n");
            txtResultado.append("Costo: $" + alquiler.getCostoTotal() + "\n\n");

            // MongoDB
            try {
                if (ConexionMongo.guardarAlquiler(alquiler)) {
                    txtResultado.append("📊 Datos guardados en MongoDB Atlas!\n");
                }
            } catch (Exception ex) {
                txtResultado.append("⚠️ Alquiler registrado localmente\n");
            }

            limpiarFormulario();

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Los días deben ser un número", "Error", JOptionPane.ERROR_MESSAGE);
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void limpiarFormulario() {
        cliente.setText("");
        txtDocumentoCliente.setText("");
        diasText.setText("");
        cmbVehiculos.setSelectedIndex(0);
        cliente.requestFocus();
    }

    private void mostrarEstadisticas() {
        StringBuilder stats = new StringBuilder();
        stats.append("=== ESTADÍSTICAS DEVRENTAL ===\n");
        stats.append("Total Vehículos: ").append(agencia.getInventario().size()).append("\n");
        stats.append("Total Alquileres: ").append(agencia.getHistorialAlquileres().size()).append("\n");

        double ingresos = agencia.getHistorialAlquileres().stream()
                .mapToDouble(Alquiler::getCostoTotal)
                .sum();
        stats.append("Ingresos Totales: $").append(String.format("%.2f", ingresos)).append("\n");

        txtResultado.setText(stats.toString());
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MainFrame().setVisible(true));
    }
}