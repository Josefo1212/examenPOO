package Views;

import Model.Vehiculos;
import Controller.VehiculoController;

import javax.swing.*;
import java.awt.*;

public class Ventana extends JFrame {

    private JPanel panelFormulario;
    private JTextArea areaResultado;
    private DefaultListModel<Vehiculos> modeloListaVehiculos;
    private JList<Vehiculos> listaVehiculos;
    private VehiculoController vehiculoController = new VehiculoController();

    public Ventana() {
        setTitle("Registro de Vehículos");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800, 500);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Panel superior con botones de tipo de vehículo
        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton btnMoto = new JButton("Moto");
        JButton btnBicicleta = new JButton("Bicicleta");
        JButton btnCarro = new JButton("Carro");

        panelBotones.add(btnMoto);
        panelBotones.add(btnBicicleta);
        panelBotones.add(btnCarro);

        add(panelBotones, BorderLayout.NORTH);

        // Panel central con formulario a la izquierda y lista a la derecha
        JPanel panelCentro = new JPanel(new GridLayout(1, 2));

        // Panel de formulario (izquierda)
        panelFormulario = new JPanel();
        panelFormulario.setLayout(new GridBagLayout());
        panelCentro.add(panelFormulario);

        // Panel de lista de vehículos (derecha)
        modeloListaVehiculos = new DefaultListModel<>();
        listaVehiculos = new JList<>(modeloListaVehiculos);
        listaVehiculos.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        listaVehiculos.setCellRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(JList<?> list, Object value, int index, boolean isSelected, boolean cellHasFocus) {
                Component c = super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
                if (value instanceof Vehiculos) {
                    Vehiculos v = (Vehiculos) value;
                    setText(v.getMarca() + " - " + v.getModelo() + " (" + v.getClass().getSimpleName() + ")");
                }
                return c;
            }
        });
        JScrollPane scrollLista = new JScrollPane(listaVehiculos);
        panelCentro.add(scrollLista);

        add(panelCentro, BorderLayout.CENTER);

        // Área de texto para mostrar la información del vehículo seleccionado
        areaResultado = new JTextArea(4, 40);
        areaResultado.setEditable(false);
        areaResultado.setLineWrap(true);
        areaResultado.setWrapStyleWord(true);
        JScrollPane scroll = new JScrollPane(areaResultado);
        add(scroll, BorderLayout.SOUTH);

        // Al inicio, no mostrar ninguna descripción
        areaResultado.setText("");

        // Cuando selecciono un vehículo en la lista, muestro su descripción usando mostrarInformacion()
        listaVehiculos.addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                Vehiculos seleccionado = listaVehiculos.getSelectedValue();
                if (seleccionado != null) {
                    String descripcion = vehiculoController.obtenerDescripcion(seleccionado);
                    areaResultado.setText(descripcion);
                } else {
                    areaResultado.setText("");
                }
            }
        });

        // Listeners de los botones
        btnMoto.addActionListener(e -> mostrarFormularioMoto());
        btnBicicleta.addActionListener(e -> mostrarFormularioBicicleta());
        btnCarro.addActionListener(e -> mostrarFormularioCarro());
    }

    private void limpiarFormulario() {
        panelFormulario.removeAll();
        panelFormulario.revalidate();
        panelFormulario.repaint();
    }

    // Helper para añadir campos pequeños en un GridBagLayout
    private void agregarCampo(GridBagConstraints gbc, int fila, String etiqueta, JComponent campo) {
        gbc.gridx = 0;
        gbc.gridy = fila;
        gbc.weightx = 0;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.WEST;
        panelFormulario.add(new JLabel(etiqueta), gbc);

        gbc.gridx = 1;
        gbc.weightx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        campo.setPreferredSize(new Dimension(120, 24));
        panelFormulario.add(campo, gbc);
    }

    private void mostrarFormularioMoto() {
        limpiarFormulario();

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(2, 2, 2, 2);

        JTextField txtMarca = new JTextField();
        JTextField txtModelo = new JTextField();
        JTextField txtYear = new JTextField();
        JTextField txtColor = new JTextField();
        JTextField txtFabricante = new JTextField();

        JTextField txtCilindraje = new JTextField();
        JTextField txtTipoMoto = new JTextField();
        JTextField txtTipoMotor = new JTextField();

        int fila = 0;
        agregarCampo(gbc, fila++, "Marca:", txtMarca);
        agregarCampo(gbc, fila++, "Modelo:", txtModelo);
        agregarCampo(gbc, fila++, "Año:", txtYear);
        agregarCampo(gbc, fila++, "Color:", txtColor);
        agregarCampo(gbc, fila++, "Fabricante:", txtFabricante);
        agregarCampo(gbc, fila++, "Cilindraje (cc):", txtCilindraje);
        agregarCampo(gbc, fila++, "Tipo de moto:", txtTipoMoto);
        agregarCampo(gbc, fila++, "Tipo de motor:", txtTipoMotor);

        JButton btnCrear = new JButton("Crear Moto");
        gbc.gridx = 0;
        gbc.gridy = fila;
        gbc.gridwidth = 2;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.CENTER;
        panelFormulario.add(btnCrear, gbc);

        btnCrear.addActionListener(e -> {
            try {
                String marca = txtMarca.getText();
                String modelo = txtModelo.getText();
                int year = Integer.parseInt(txtYear.getText());
                String color = txtColor.getText();
                String fabricante = txtFabricante.getText();
                int cilindraje = Integer.parseInt(txtCilindraje.getText());
                String tipoMoto = txtTipoMoto.getText();
                String tipoMotor = txtTipoMotor.getText();

                Vehiculos moto = vehiculoController.crearMoto(marca, modelo, year, color, fabricante,
                        cilindraje, tipoMoto, tipoMotor);

                modeloListaVehiculos.addElement(moto);
                listaVehiculos.setSelectedIndex(modeloListaVehiculos.size() - 1);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(Ventana.this,
                        "Revisa los campos numéricos (Año, Cilindraje)");
            }
        });

        panelFormulario.revalidate();
        panelFormulario.repaint();
    }

    private void mostrarFormularioBicicleta() {
        limpiarFormulario();

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(2, 2, 2, 2);

        // Campos comunes
        JTextField txtMarca = new JTextField();
        JTextField txtModelo = new JTextField();
        JTextField txtYear = new JTextField();
        JTextField txtColor = new JTextField();
        JTextField txtFabricante = new JTextField();

        // Campos específicos
        JTextField txtTipo = new JTextField();
        JTextField txtNumeroCambios = new JTextField();
        JTextField txtMaterialCuadro = new JTextField();

        int fila = 0;
        agregarCampo(gbc, fila++, "Marca:", txtMarca);
        agregarCampo(gbc, fila++, "Modelo:", txtModelo);
        agregarCampo(gbc, fila++, "Año:", txtYear);
        agregarCampo(gbc, fila++, "Color:", txtColor);
        agregarCampo(gbc, fila++, "Fabricante:", txtFabricante);
        agregarCampo(gbc, fila++, "Tipo de bicicleta:", txtTipo);
        agregarCampo(gbc, fila++, "Número de cambios:", txtNumeroCambios);
        agregarCampo(gbc, fila++, "Material del cuadro:", txtMaterialCuadro);

        JButton btnCrear = new JButton("Crear Bicicleta");
        gbc.gridx = 0;
        gbc.gridy = fila;
        gbc.gridwidth = 2;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.CENTER;
        panelFormulario.add(btnCrear, gbc);

        btnCrear.addActionListener(e -> {
            try {
                String marca = txtMarca.getText();
                String modelo = txtModelo.getText();
                int year = Integer.parseInt(txtYear.getText());
                String color = txtColor.getText();
                String fabricante = txtFabricante.getText();
                String tipo = txtTipo.getText();
                int numeroCambios = Integer.parseInt(txtNumeroCambios.getText());
                String materialCuadro = txtMaterialCuadro.getText();

                Vehiculos bici = vehiculoController.crearBicicleta(marca, modelo, year, color, fabricante, tipo, numeroCambios, materialCuadro);

                modeloListaVehiculos.addElement(bici);
                listaVehiculos.setSelectedIndex(modeloListaVehiculos.size() - 1);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(Ventana.this, "Revisa los campos numéricos (Año, Número de cambios)");
            }
        });

        panelFormulario.revalidate();
        panelFormulario.repaint();
    }

    private void mostrarFormularioCarro() {
        limpiarFormulario();

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(2, 2, 2, 2);

        // Campos comunes
        JTextField txtMarca = new JTextField();
        JTextField txtModelo = new JTextField();
        JTextField txtYear = new JTextField();
        JTextField txtColor = new JTextField();
        JTextField txtFabricante = new JTextField();

        // Campos específicos
        JTextField txtMotor = new JTextField();
        JTextField txtTransmision = new JTextField();

        int fila = 0;
        agregarCampo(gbc, fila++, "Marca:", txtMarca);
        agregarCampo(gbc, fila++, "Modelo:", txtModelo);
        agregarCampo(gbc, fila++, "Año:", txtYear);
        agregarCampo(gbc, fila++, "Color:", txtColor);
        agregarCampo(gbc, fila++, "Fabricante:", txtFabricante);
        agregarCampo(gbc, fila++, "Motor:", txtMotor);
        agregarCampo(gbc, fila++, "Transmisión:", txtTransmision);

        JButton btnCrear = new JButton("Crear Carro");
        gbc.gridx = 0;
        gbc.gridy = fila;
        gbc.gridwidth = 2;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.CENTER;
        panelFormulario.add(btnCrear, gbc);

        btnCrear.addActionListener(e -> {
            try {
                String marca = txtMarca.getText();
                String modelo = txtModelo.getText();
                int year = Integer.parseInt(txtYear.getText());
                String color = txtColor.getText();
                String fabricante = txtFabricante.getText();
                String motor = txtMotor.getText();
                String transmision = txtTransmision.getText();

                Vehiculos carro = vehiculoController.crearCarro(marca, modelo, year, color, fabricante, motor, transmision);

                modeloListaVehiculos.addElement(carro);
                listaVehiculos.setSelectedIndex(modeloListaVehiculos.size() - 1);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(Ventana.this, "Revisa los campos numéricos (Año)");
            }
        });

        panelFormulario.revalidate();
        panelFormulario.repaint();
    }
}