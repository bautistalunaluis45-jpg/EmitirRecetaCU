/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package DAO;

import Model.Receta;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 *
 * @author luisb
 */
public interface IRecetaDAO {
    
    void guardar(Receta receta) throws Exception;
    Receta buscarPorId(Long id) throws Exception;
    List<Receta> listarTodas() throws Exception;
    void actualizar(Receta receta) throws Exception;
    void eliminar(Long id) throws Exception;

    // Consultas especiales
    List<Receta> buscarPorPaciente(Long pacienteId) throws Exception;

    List<Receta> buscarPorDoctor(Long doctorId) throws Exception;

    Receta buscarPorCita(Long citaId) throws Exception;
}