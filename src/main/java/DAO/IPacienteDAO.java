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
public interface IPacienteDAO {
    
    void guardar(Paciente paciente) throws Exception;
    Optional<Paciente> buscarPorId(Long id) throws Exception;
    void actualizar(Paciente paciente) throws Exception;
    void eliminar(Long id) throws Exception;
    List<Paciente> obtenerTodos() throws Exception;
    List<Cita> obtenerCitasPorPaciente(Long pacienteId) throws Exception;

    
    
}
