package View;

import DAO.IMedicamentoDAO;
import DAO.IPacienteDAO;
import DAO.impl.MedicamentoDAO;
import DAO.impl.PacienteDAO;
import DTO.DoctorDTO;
import DTO.MedicamentoDTO;
import DTO.PacienteDTO;
import Mappers.MedicamentoMapper;
import Mappers.PacienteMapper;
import Model.Medicamento;
import Model.Paciente;
import Model.Presentacion;
import Service.impl.ControlEmisionReceta;
import View.SeleccionarPacienteDialog;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class EmitirRecetaGUI extends JFrame {

    private List<PacienteDTO> listaPacientes;
    private DoctorDTO doctorLogueado;
    private JTextField txtDoctor, txtEmail, txtEspecialidad, txtCedula;
    private JTextField txtNombre, txtFechaNacimiento, txtSeguroMedico, txtTipoSangre;
    private JButton btnSeleccionarPaciente;
    private JTextArea txtIndicaciones;
    private JTable tableDetalles;
    private DefaultTableModel tableModel;
    private JButton btnAgregarDetalle, btnGuardarReceta;
    private List<MedicamentoDTO> medicamentos;
    private final List<MedicamentoDTO> medicamentosSeleccionados;
    private JButton btnEliminarMedicamento;
    private IPacienteDAO pacienteDAO;
    private IMedicamentoDAO medicamentoDAO; 
    private MedicamentoMapper medicamentoMapper;
    private PacienteDTO pacienteSeleccionado;


    private Font font = new Font("Arial", Font.BOLD, 16); // Fuente uniforme

    public EmitirRecetaGUI(DoctorDTO doctorLogueado) {
        this.doctorLogueado = doctorLogueado;
        this.medicamentosSeleccionados = new ArrayList<>(); 
        setTitle("Emitir Receta");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1300, 700);
        setLocationRelativeTo(null);
        this.pacienteDAO = new PacienteDAO();
        this.medicamentoDAO = new MedicamentoDAO();
        this.medicamentoMapper = new MedicamentoMapper();
        initComponents();
        
    }

    private void initComponents() {
        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5,5,5,5);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        //precargarDatos
        precargaDeDatos();

        // Lista de medicamentos de ejemplo
        try {
            medicamentos = MedicamentoMapper.toDTOList(medicamentoDAO.obtenerTodos());
        } catch (Exception e) {
            System.err.println("Error al cargar los medicamentos");
        }
        
        // Lista de pacientes de ejemplo
        try {
            listaPacientes = PacienteMapper.toDTOList(pacienteDAO.obtenerTodos());
        } catch (Exception e) {
            System.err.println("Error al cargar los pacientes");

        }

        // Paleta de colores
        Color labelColor = new Color(207, 230, 232);
        Color fieldColor = Color.white;
        Color buttonColor = new Color(151, 183, 186);

        // ---------------- Doctor ----------------
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.anchor = GridBagConstraints.WEST; // Alinea el label a la izquierda
        gbc.insets = new Insets(10, 5, 0, 0); // Espacio a la derecha del label
        panel.add(crearLabel("Doctor:", labelColor), gbc);

        // Posición del TextField
        gbc.gridx = 1;
        gbc.gridy = 0;
        gbc.fill = GridBagConstraints.HORIZONTAL; // Hace que el TextField ocupe el ancho disponible
        gbc.weightx = 1.0; // Permite que crezca horizontalmente cuando la ventana se agrande
        gbc.insets = new Insets(5, 5, 0, 10); // Sin margen extra
        txtDoctor = crearTextField(fieldColor);
        txtDoctor.setText(doctorLogueado.getNombreCompleto());
        txtDoctor.setEditable(false);
        panel.add(txtDoctor, gbc);

        gbc.gridx = 2;
        panel.add(crearLabel("Email:", labelColor), gbc);
        gbc.gridx = 3;
        txtEmail = crearTextField(fieldColor);
        txtEmail.setText(doctorLogueado.getEmail());
        txtEmail.setEditable(false);
        panel.add(txtEmail, gbc);

        gbc.gridx = 0; gbc.gridy = 1;
        panel.add(crearLabel("Especialidad:", labelColor), gbc);
        gbc.gridx = 1;
        txtEspecialidad = crearTextField(fieldColor);
        txtEspecialidad.setText(doctorLogueado.getEspecialidad());
        txtEspecialidad.setEditable(false);
        panel.add(txtEspecialidad, gbc);

        gbc.gridx = 2;
        panel.add(crearLabel("Cédula:", labelColor), gbc);
        gbc.gridx = 3;
        txtCedula = crearTextField(fieldColor);
        txtCedula.setText(doctorLogueado.getCedulaProfesional());
        txtCedula.setEditable(false);
        panel.add(txtCedula, gbc);

        // ---------------- Botón seleccionar paciente ----------------
        gbc.gridx = 0; gbc.gridy = 2; gbc.gridwidth = 4;
        btnSeleccionarPaciente = new JButton("Seleccionar Paciente");
        btnSeleccionarPaciente.setBackground(buttonColor);
        btnSeleccionarPaciente.setForeground(Color.WHITE);
        btnSeleccionarPaciente.setFont(font);
        panel.add(btnSeleccionarPaciente, gbc);
        gbc.gridwidth = 1;

        btnSeleccionarPaciente.addActionListener(e -> {
            SeleccionarPacienteDialog dialog = new SeleccionarPacienteDialog(this, listaPacientes);
            dialog.setVisible(true);

            PacienteDTO paciente = dialog.getPacienteSeleccionado();
            pacienteSeleccionado = paciente;

            if (paciente != null) {
                txtNombre.setText(paciente.getNombreCompleto());
                txtFechaNacimiento.setText(paciente.getFechaNacimiento().toString());
                txtSeguroMedico.setText(paciente.getSeguroMedico());
                txtTipoSangre.setText(paciente.getTipoSangre());

                txtNombre.setEditable(false);
                txtFechaNacimiento.setEditable(false);
                txtSeguroMedico.setEditable(false);
                txtTipoSangre.setEditable(false);
            }
        });

        // ---------------- Paciente ----------------
        gbc.gridx = 0; gbc.gridy = 3;
        panel.add(crearLabel("Nombre:", labelColor), gbc);
        gbc.gridx = 1;
        txtNombre = crearTextField(fieldColor);
        panel.add(txtNombre, gbc);

        gbc.gridx = 2;
        panel.add(crearLabel("Fecha nacimiento:", labelColor), gbc);
        gbc.gridx = 3;
        txtFechaNacimiento = crearTextField(fieldColor);
        panel.add(txtFechaNacimiento, gbc);

        gbc.gridx = 0; gbc.gridy = 4;
        panel.add(crearLabel("Seguro Médico:", labelColor), gbc);
        gbc.gridx = 1;
        txtSeguroMedico = crearTextField(fieldColor);
        panel.add(txtSeguroMedico, gbc);

        gbc.gridx = 2;
        panel.add(crearLabel("Tipo de sangre:", labelColor), gbc);
        gbc.gridx = 3;
        txtTipoSangre = crearTextField(fieldColor);
        panel.add(txtTipoSangre, gbc);

        // ---------------- Indicaciones ----------------
        gbc.gridx = 0; gbc.gridy = 5; gbc.gridwidth = 4;
        panel.add(crearLabel("Indicaciones generales:", labelColor), gbc);

        gbc.gridy = 6; gbc.fill = GridBagConstraints.BOTH; gbc.weightx = 1.0; gbc.weighty = 0.2;
        txtIndicaciones = new JTextArea(4, 20);
        txtIndicaciones.setBackground(fieldColor);
        txtIndicaciones.setForeground(Color.BLACK);
        txtIndicaciones.setFont(font);
        panel.add(new JScrollPane(txtIndicaciones), gbc);

        // ---------------- Tabla de Medicamentos ----------------
        gbc.gridy = 7; gbc.fill = GridBagConstraints.BOTH; gbc.weighty = 0.5;
        gbc.insets = new Insets(5, 10, 5, 10);
        String[] columnas = {"Nombre", "Sustancia", "Concentración", "Presentación"};
        tableModel = new DefaultTableModel(columnas, 0);
        tableDetalles = new JTable(tableModel);
        tableDetalles.setFont(font);
        tableDetalles.setForeground(Color.BLACK);
        tableDetalles.setBackground(fieldColor);
        panel.add(new JScrollPane(tableDetalles), gbc);

        // ---------------- Botones ----------------
        gbc.gridy = 8; gbc.gridx = 0; gbc.gridwidth = 1;
        gbc.fill = GridBagConstraints.NONE;
        btnAgregarDetalle = new JButton("Agregar Detalle");
        btnAgregarDetalle.setBackground(buttonColor);
        btnAgregarDetalle.setForeground(Color.BLACK);
        btnAgregarDetalle.setFont(font);
        panel.add(btnAgregarDetalle, gbc);

        btnAgregarDetalle.addActionListener(e -> {
            SeleccionarMedicamentoDialog dialog = new SeleccionarMedicamentoDialog(this, medicamentos, medicamentosSeleccionados);
            dialog.setVisible(true);

            MedicamentoDTO seleccionado = dialog.getMedicamentoSeleccionado();
            if (seleccionado != null) {
                medicamentosSeleccionados.add(seleccionado);
                tableModel.addRow(new Object[]{
                        seleccionado.getNombre(),
                        seleccionado.getSustancia(),
                        seleccionado.getConcentracion(),
                        seleccionado.getPresentacion()
                });
            }
        });
        
        gbc.gridx = 1;           // CENTRO entre 0 y 2
        gbc.gridy = 8;
        gbc.gridwidth = 1;
        gbc.fill = GridBagConstraints.NONE;  // Para que no se estire
        gbc.anchor = GridBagConstraints.CENTER;

        btnEliminarMedicamento = new JButton("Eliminar Seleccionado");
        btnEliminarMedicamento.setBackground(buttonColor);
        btnEliminarMedicamento.setForeground(Color.BLACK);
        btnEliminarMedicamento.setFont(font);
        btnEliminarMedicamento.addActionListener(e -> eliminarMedicamentoSeleccionado());

        panel.add(btnEliminarMedicamento, gbc);
        
        gbc.gridx = 2;
        btnGuardarReceta = new JButton("Guardar Receta");
        btnGuardarReceta.setBackground(buttonColor);
        btnGuardarReceta.setForeground(Color.BLACK);
        btnGuardarReceta.setFont(font);
        btnGuardarReceta.addActionListener(e -> guardarReceta(e));
        panel.add(btnGuardarReceta, gbc);

        // ---------------- Agregar panel al JFrame ----------------
        this.setContentPane(panel);
    }

    // ---------------- Métodos auxiliares ----------------
    private JLabel crearLabel(String texto, Color color) {
        JLabel label = new JLabel(texto);
        label.setOpaque(true);
        label.setBackground(color);
        label.setForeground(Color.BLACK);
        label.setFont(font);
        return label;
    }
    
    private void precargaDeDatos() {
        
        List<Paciente> pacientes = List.of(
        new Paciente(
            "Carlos", "Ramírez", "DNI001",
            "carlos.ramirez@example.com",
            LocalDate.of(1990, 3, 15),
            "O+",
            "Seguro Popular",
            List.of(1L, 2L)
        ),
        new Paciente(
            "María", "López", "DNI002",
            "maria.lopez@example.com",
            LocalDate.of(1985, 7, 22),
            "A+",
            "IMSS",
            List.of(3L)
        ),
        new Paciente(
            "José", "Martínez", "DNI003",
            "jose.martinez@example.com",
            LocalDate.of(1978, 11, 5),
            "B-",
            "ISSSTE",
            List.of()
        ),
        new Paciente(
            "Ana", "García", "DNI004",
            "ana.garcia@example.com",
            LocalDate.of(1995, 1, 30),
            "AB+",
            "Particular",
            List.of(10L, 11L, 12L)
        ),
        new Paciente(
            "Luis", "Torres", "DNI005",
            "luis.torres@example.com",
            LocalDate.of(2000, 6, 10),
            "O-",
            "Seguro Privado",
            List.of()
        )
    );

// Guardar en BD
        pacientes.forEach(p -> {
            try {
                pacienteDAO.guardar(p);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
        
        List<Medicamento> medicamentos = List.of(
        new Medicamento(
            "Ibuprofeno",
            "Ibuprofeno",
            "400mg",
            Presentacion.TABLETA
        ),
        new Medicamento(
            "Paracetamol",
            "Acetaminofén",
            "500mg",
            Presentacion.TABLETA
        ),
        new Medicamento(
            "Amoxicilina",
            "Amoxicilina",
            "500mg",
            Presentacion.CAPSULA
        ),
        new Medicamento(
            "Omeprazol",
            "Omeprazol",
            "20mg",
            Presentacion.CAPSULA
        ),
        new Medicamento(
            "Salbutamol",
            "Salbutamol",
            "100mcg",
            Presentacion.CAPSULA
        )
    );

    medicamentos.forEach(m -> {
        try {
            medicamentoDAO.guardar(m);
        } catch (Exception e) {
            e.printStackTrace();
        }
    });
            }

        
    

    private JTextField crearTextField(Color color) {
        JTextField field = new JTextField(15);
        field.setBackground(color);
        field.setForeground(Color.BLACK);
        field.setFont(font);
        return field;
    }
    
    private void eliminarMedicamentoSeleccionado() {
        int fila = tableDetalles.getSelectedRow();

        if (fila == -1) {
            JOptionPane.showMessageDialog(this,
                    "Selecciona un medicamento de la tabla para eliminarlo.",
                    "Sin selección",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        tableModel.removeRow(fila);

        // Eliminar de la lista interna
        if (fila < medicamentosSeleccionados.size()) {
            medicamentosSeleccionados.remove(fila);
        }

        JOptionPane.showMessageDialog(this, "Medicamento eliminado.", "Éxito",
                JOptionPane.INFORMATION_MESSAGE);
    }

    private void guardarReceta(ActionEvent e) {
       
        try {
            ControlEmisionReceta control = new ControlEmisionReceta();
            control.emitirReceta(pacienteSeleccionado.getId(), doctorLogueado.getId(), medicamentosSeleccionados, txtIndicaciones.getText());
            JOptionPane.showMessageDialog(this, "Receta guardada exitosamente!");

        }   catch (Exception i){
            JOptionPane.showMessageDialog(this,
                    i.getMessage(),
                    "Error",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }
    }
}