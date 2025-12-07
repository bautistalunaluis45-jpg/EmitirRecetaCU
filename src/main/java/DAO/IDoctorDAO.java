/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;

import Model.Cita;
import Model.Doctor;
import Model.Paciente;
import java.util.List;
import java.util.Optional;

/**
 *
 * @author luisb
 */
public interface IDoctorDAO {
    

    // CRUD básico
    void guardar(Doctor doctor) throws Exception;
    Optional<Doctor> buscarPorId(Long id) throws Exception;
    void actualizar(Doctor doctor) throws Exception;
    void eliminar(Long id) throws Exception;
    List<Doctor> obtenerTodos() throws Exception;
    public Optional<Doctor> buscarPorDni(String dni) throws Exception;

    List<Cita> obtenerCitasPorDoctor(Long doctorId) throws Exception; // Todas las citas del doctor
    
}
