

package envios;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;

public class Logistica extends JFrame {
    private GestorEnvios gestor = new GestorEnvios();

    private JTextField txtCodigo, txtCliente, txtPeso, txtDistancia, txtEliminar;
    private JComboBox<String> comboTipo;
    private DefaultTableModel modeloTabla;
    private JTable tabla;

    public Logistica() {
        setTitle("Sistema de Logística - Envíos");
        setSize(800, 500);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Panel superior
        JPanel panelSuperior = new JPanel(new GridLayout(2, 5, 5, 5));
        panelSuperior.setBorder(BorderFactory.createTitledBorder("Registrar envío"));

        txtCodigo = new JTextField();
        txtCliente = new JTextField();
        txtPeso = new JTextField();
        txtDistancia = new JTextField();
        comboTipo = new JComboBox<>(new String[]{"Terrestre", "Aéreo", "Marítimo"});

        panelSuperior.add(new JLabel("Código:"));
        panelSuperior.add(new JLabel("Cliente:"));
        panelSuperior.add(new JLabel("Peso (kg):"));
        panelSuperior.add(new JLabel("Distancia (km):"));
        panelSuperior.add(new JLabel("Tipo:"));

        panelSuperior.add(txtCodigo);
        panelSuperior.add(txtCliente);
        panelSuperior.add(txtPeso);
        panelSuperior.add(txtDistancia);
        panelSuperior.add(comboTipo);

        JButton btnAgregar = new JButton("Agregar Envío");
        btnAgregar.addActionListener(e -> agregarEnvio());

        // Panel central (tabla)
        modeloTabla = new DefaultTableModel(new Object[]{"Código", "Cliente", "Tipo", "Peso", "Distancia", "Tarifa"}, 0);
        tabla = new JTable(modeloTabla);
        JScrollPane scroll = new JScrollPane(tabla);

        // Panel inferior (eliminar)
        JPanel panelInferior = new JPanel(new FlowLayout());
        panelInferior.setBorder(BorderFactory.createTitledBorder("Eliminar envío"));
        txtEliminar = new JTextField(10);
        JButton btnEliminar = new JButton("Eliminar");
        btnEliminar.addActionListener(e -> eliminarEnvio());
        panelInferior.add(new JLabel("Código:"));
        panelInferior.add(txtEliminar);
        panelInferior.add(btnEliminar);

        // Añadir componentes
        add(panelSuperior, BorderLayout.NORTH);
        add(scroll, BorderLayout.CENTER);
        add(panelInferior, BorderLayout.SOUTH);
        add(btnAgregar, BorderLayout.EAST);
    }

    private void agregarEnvio() {
        try {
            String codigo = txtCodigo.getText();
            String cliente = txtCliente.getText();
            double peso = Double.parseDouble(txtPeso.getText());
            double distancia = Double.parseDouble(txtDistancia.getText());
            String tipo = comboTipo.getSelectedItem().toString();

            Envio envio = switch (tipo) {
                case "Terrestre" -> new Terrestre(codigo, cliente, peso, distancia);
                case "Aéreo" -> new Aereo(codigo, cliente, peso, distancia);
                case "Marítimo" -> new Maritimo(codigo, cliente, peso, distancia);
                default -> null;
            };

            if (envio != null) {
                gestor.agregarEnvio(envio);
                actualizarTabla();
                limpiarCampos();
                JOptionPane.showMessageDialog(this, "✅ Envío agregado correctamente.");
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "⚠️ Datos inválidos, verifica los campos.");
        }
    }

    private void eliminarEnvio() {
        String codigo = txtEliminar.getText();
        if (gestor.eliminarEnvio(codigo)) {
            actualizarTabla();
            JOptionPane.showMessageDialog(this, "✅ Envío eliminado.");
        } else {
            JOptionPane.showMessageDialog(this, "❌ No se encontró ese código.");
        }
    }

    private void actualizarTabla() {
        modeloTabla.setRowCount(0);
        for (Envio e : gestor.getListaEnvios()) {
            String tipo = e.getClass().getSimpleName();
            modeloTabla.addRow(new Object[]{
                    e.getCodigo(),
                    e.getCliente(),
                    tipo,
                    e.getPeso(),
                    e.getDistancia(),
                    e.calcularTarifa()
            });
        }
    }

    private void limpiarCampos() {
        txtCodigo.setText("");
        txtCliente.setText("");
        txtPeso.setText("");
        txtDistancia.setText("");
        comboTipo.setSelectedIndex(0);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Logistica().setVisible(true));
    }
}
