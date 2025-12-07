package View;

import DTO.MedicamentoDTO;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.List;

public class SeleccionarMedicamentoDialog extends JDialog {

    private JTable tableMedicamentos;
    private DefaultTableModel tableModel;
    private JTextField txtBusqueda;
    private JButton btnSeleccionar, btnCancelar, btnBuscar;
    private List<MedicamentoDTO> medicamentos;
    private List<MedicamentoDTO> medicamentosOcupados;
    
    private MedicamentoDTO medicamentoSeleccionado;

    private final Font font = new Font("Arial", Font.PLAIN, 14);

    public SeleccionarMedicamentoDialog(JFrame parent, List<MedicamentoDTO> medicamentos, List<MedicamentoDTO> medicamentosOcupados) {
        super(parent, "Seleccionar Medicamento", true);
        setSize(800, 450);
        setLocationRelativeTo(parent);
        this.medicamentosOcupados = medicamentosOcupados;
        initComponents(medicamentos);
        
    }

    private void initComponents(List<MedicamentoDTO> medicamentos) {
        
        
        
        setLayout(new BorderLayout(10, 10));

        // ------------------ Panel superior de búsqueda ------------------
        JPanel panelBusqueda = new JPanel(new BorderLayout(5, 5));
        panelBusqueda.setBorder(BorderFactory.createEmptyBorder(10, 10, 0, 10));

        JLabel lblBuscar = new JLabel("Buscar medicamento:");
        lblBuscar.setFont(font);
        panelBusqueda.add(lblBuscar, BorderLayout.WEST);

        txtBusqueda = new JTextField();
        txtBusqueda.setFont(font);
        panelBusqueda.add(txtBusqueda, BorderLayout.CENTER);

        btnBuscar = new JButton("Buscar");
        btnBuscar.setFont(font);
        panelBusqueda.add(btnBuscar, BorderLayout.EAST);

        add(panelBusqueda, BorderLayout.NORTH);

        // ------------------ Tabla con Scroll ------------------
        String[] columnas = {"Nombre", "Sustancia", "Concentración", "Presentación"};
        tableModel = new DefaultTableModel(columnas, 0);
        tableMedicamentos = new JTable(tableModel);
        tableMedicamentos.setFont(font);
        tableMedicamentos.setRowHeight(25);

        JScrollPane scroll = new JScrollPane(tableMedicamentos);
        scroll.setBorder(BorderFactory.createEmptyBorder(0, 10, 0, 10));
        add(scroll, BorderLayout.CENTER);

        // Cargar datos iniciales
        medicamentos.forEach(m -> tableModel.addRow(new Object[]{
                m.getNombre(), m.getSustancia(), m.getConcentracion(), m.getPresentacion()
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
            medicamentos.stream()
                    .filter(m -> m.getNombre().toLowerCase().contains(filtro))
                    .forEach(m -> tableModel.addRow(new Object[]{
                            m.getNombre(), m.getSustancia(), m.getConcentracion(), m.getPresentacion()
                    }));
        });

        // Seleccionar medicamento
        btnSeleccionar.addActionListener(e -> {
            int fila = tableMedicamentos.getSelectedRow();
            if (fila < 0) {
                JOptionPane.showMessageDialog(this, "Seleccione un medicamento.");
                return;
            }

            String nombre = (String) tableModel.getValueAt(fila, 0);

            // Buscar el medicamento real desde la lista "medicamentos"
            MedicamentoDTO seleccionado = medicamentos.stream()
                    .filter(m -> m.getNombre().equals(nombre))
                    .findFirst()
                    .orElse(null);

            if (seleccionado == null) {
                JOptionPane.showMessageDialog(this, "Error al seleccionar el medicamento.");
                return;
            }

            // ❗ VALIDAR SI YA ESTÁ OCUPADO ❗
            boolean yaExiste = medicamentosOcupados.stream()
                    .anyMatch(m -> m.getId().equals(seleccionado.getId()));

            if (yaExiste) {
                JOptionPane.showMessageDialog(this,
                        "Este medicamento ya fue agregado a la receta.",
                        "Medicamento repetido",
                        JOptionPane.ERROR_MESSAGE);
                return;
            }

            // Si pasa las validaciones, asignamos y cerramos
            medicamentoSeleccionado = seleccionado;
            dispose();
});

        // Cancelar
        btnCancelar.addActionListener(e -> {
            medicamentoSeleccionado = null;
            dispose();
        });
    }

    public MedicamentoDTO getMedicamentoSeleccionado() {
        return medicamentoSeleccionado;
    }
}
