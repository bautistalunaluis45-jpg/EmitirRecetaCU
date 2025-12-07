package View;

import DTO.PacienteDTO;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.List;

public class SeleccionarPacienteDialog extends JDialog {

    private JTable tablePacientes;
    private DefaultTableModel tableModel;
    private JTextField txtBusqueda;
    private JButton btnSeleccionar, btnCancelar, btnBuscar;

    private PacienteDTO pacienteSeleccionado;

    private final Font font = new Font("Arial", Font.PLAIN, 14);

    public SeleccionarPacienteDialog(JFrame parent, List<PacienteDTO> pacientes) {
        super(parent, "Seleccionar Paciente", true);
        setSize(700, 450);
        setLocationRelativeTo(parent);
        initComponents(pacientes);
    }

    private void initComponents(List<PacienteDTO> pacientes) {
        setLayout(new BorderLayout(10, 10));

        // ------------------ Panel superior de búsqueda ------------------
        JPanel panelBusqueda = new JPanel(new BorderLayout(5, 5));
        panelBusqueda.setBorder(BorderFactory.createEmptyBorder(10, 10, 0, 10));

        JLabel lblBuscar = new JLabel("Buscar paciente:");
        lblBuscar.setFont(font);
        panelBusqueda.add(lblBuscar, BorderLayout.WEST);

        txtBusqueda = new JTextField();
        txtBusqueda.setFont(font);
        panelBusqueda.add(txtBusqueda, BorderLayout.CENTER);

        // Botón buscar
        btnBuscar = new JButton("Buscar");
        btnBuscar.setFont(font);
        panelBusqueda.add(btnBuscar, BorderLayout.EAST);

        add(panelBusqueda, BorderLayout.NORTH);

        // ------------------ Tabla con Scroll ------------------
        String[] columnas = {"Nombre", "Fecha Nacimiento", "Seguro"};
        tableModel = new DefaultTableModel(columnas, 0);
        tablePacientes = new JTable(tableModel);
        tablePacientes.setFont(font);
        tablePacientes.setRowHeight(25);

        JScrollPane scroll = new JScrollPane(tablePacientes);
        scroll.setBorder(BorderFactory.createEmptyBorder(0, 10, 0, 10));
        add(scroll, BorderLayout.CENTER);

        // Cargar datos iniciales
        pacientes.forEach(p -> tableModel.addRow(new Object[]{
                p.getNombreCompleto(), p.getFechaNacimiento(), p.getSeguroMedico()
        }));

        // ------------------ Panel botones ------------------
        JPanel panelBotones = new JPanel();
        panelBotones.setBorder(BorderFactory.createEmptyBorder(0, 10, 10, 10));

        btnSeleccionar = new JButton("Seleccionar");
        btnSeleccionar.setFont(font);
        btnCancelar = new JButton("Cancelar");
        btnCancelar.setFont(font);

        panelBotones.add(btnSeleccionar);
        panelBotones.add(btnCancelar);
        add(panelBotones, BorderLayout.SOUTH);

        // ------------------ Eventos ------------------

        // Filtrar tabla al presionar botón Buscar
        btnBuscar.addActionListener((ActionEvent e) -> {
            String filtro = txtBusqueda.getText().toLowerCase();
            tableModel.setRowCount(0); // limpiar tabla
            pacientes.stream()
                    .filter(p -> p.getNombreCompleto().toLowerCase().contains(filtro))
                    .forEach(p -> tableModel.addRow(new Object[]{
                            p.getNombreCompleto(), p.getFechaNacimiento(), p.getSeguroMedico()
                    }));
        });

        // Seleccionar paciente
        btnSeleccionar.addActionListener(e -> {
            int fila = tablePacientes.getSelectedRow();
            if (fila >= 0) {
                String nombre = (String) tableModel.getValueAt(fila, 0);
                pacienteSeleccionado = pacientes.stream()
                        .filter(p -> p.getNombreCompleto().equals(nombre))
                        .findFirst()
                        .orElse(null);
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Seleccione un paciente.");
            }
        });

        // Cancelar
        btnCancelar.addActionListener(e -> {
            pacienteSeleccionado = null;
            dispose();
        });
    }

    public PacienteDTO getPacienteSeleccionado() {
        return pacienteSeleccionado;
    }
}
