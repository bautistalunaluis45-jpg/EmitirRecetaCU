
import DAO.IDoctorDAO;
import DAO.impl.DoctorDAO;
import DTO.DoctorDTO;
import Mappers.DoctorMapper;
import Model.Doctor;
import View.EmitirRecetaGUI;
import java.util.Optional;
import javax.swing.SwingUtilities;

public class App {
    public static void main(String[] args) {
        Doctor doctor = new Doctor();
        doctor.setNombre("Luis");
        doctor.setApellido("Bautista");
        doctor.setDni("DNI12346");
        doctor.setEmail("luis.bautista@example.com");
        doctor.setEspecialidad("Traumatología");
        doctor.setCedulaProfesional("CED-987654");

        IDoctorDAO doctorDAO = new DoctorDAO();

        try {
            doctorDAO.guardar(doctor);
            Optional<Doctor> doctorOpt = doctorDAO.buscarPorDni(doctor.getDni());

            if (doctorOpt.isPresent()) {
                DoctorDTO dto = DoctorMapper.toDTO(doctorOpt.get());

                SwingUtilities.invokeLater(() -> {
                    EmitirRecetaGUI gui = new EmitirRecetaGUI(dto);
                    gui.setVisible(true);
                });
            } else {
                System.out.println("No se encontró el doctor.");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
