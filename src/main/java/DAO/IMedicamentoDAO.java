/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;

import Model.Medicamento;
import java.util.List;

/**
 *
 * @author luisb
 */
public interface IMedicamentoDAO {
    void guardar(Medicamento medicamento) throws Exception;
    Medicamento buscarPorId(Long id) throws Exception;
    void actualizar(Medicamento medicamento) throws Exception;
    void eliminar(Long id) throws Exception;
    List<Medicamento> obtenerTodos() throws Exception;
    List<Medicamento> buscarPorNombre(String nombre) throws Exception;
}
