
import DAO.IDoctorDAO;
import DAO.impl.DoctorDAO;
import DTO.DoctorDTO;
import Mappers.DoctorMapper;
import Model.Doctor;
import View.EmitirRecetaGUI;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import java.util.Optional;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author luisb
 */
public class TestJPA {
    public static void main(String[] args) {
        Doctor doctor = new Doctor();
        doctor.setNombre("Luis");
        doctor.setApellido("Bautista");
        doctor.setDni("DNI12345");
        doctor.setEmail("luis.bautista@example.com");
        doctor.setEspecialidad("Traumatología");
        doctor.setCedulaProfesional("CED-987654");
        IDoctorDAO doctorDAO = new DoctorDAO();
        try {
            doctorDAO.guardar(doctor);
            Optional<Doctor> doctorOpt = doctorDAO.buscarPorId(1L);
            if (doctorOpt.isPresent()) {
                DoctorDTO dto = DoctorMapper.toDTO(doctorOpt.get());
                EmitirRecetaGUI gui = new EmitirRecetaGUI(dto);
                gui.setVisible(true);}
        } catch (Exception e) {
        
        }}
        
      
}