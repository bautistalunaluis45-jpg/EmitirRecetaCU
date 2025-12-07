/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO.impl;

import DAO.IPacienteDAO;
import Model.Cita;
import Model.Paciente;
import config.EntityManagerUtil;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import java.util.List;
import java.util.Optional;

/**
 *
 * @author luisb
 */
public class PacienteDAO implements IPacienteDAO {

    private final EntityManager em;

    public PacienteDAO() {
        this.em = EntityManagerUtil.getEntityManager();
    }

    @Override
    public void guardar(Paciente paciente) throws Exception {
        try {
            em.getTransaction().begin();
            em.persist(paciente);
            em.getTransaction().commit();
        } catch (Exception e) {
            em.getTransaction().rollback();
            throw new Exception("Error al guardar el paciente", e);
        }
    }

    @Override
    public Optional<Paciente> buscarPorId(Long id) throws Exception {
        try {
            Paciente paciente = em.find(Paciente.class, id);
            return Optional.ofNullable(paciente);
        } catch (Exception e) {
            throw new Exception("Error al buscar el paciente por ID", e);
        }
    }

    @Override
    public void actualizar(Paciente paciente) throws Exception {
        try {
            em.getTransaction().begin();
            em.merge(paciente);
            em.getTransaction().commit();
        } catch (Exception e) {
            em.getTransaction().rollback();
            throw new Exception("Error al actualizar el paciente", e);
        }
    }

    @Override
    public void eliminar(Long id) throws Exception {
        try {
            Optional<Paciente> paciente = buscarPorId(id);
            if (paciente == null) return;

            em.getTransaction().begin();
            em.remove(paciente);
            em.getTransaction().commit();
        } catch (Exception e) {
            em.getTransaction().rollback();
            throw new Exception("Error al eliminar el paciente", e);
        }
    }

    @Override
    public List<Paciente> obtenerTodos() throws Exception {
        try {
            return em.createQuery("SELECT p FROM Paciente p", Paciente.class)
                     .getResultList();
        } catch (Exception e) {
            throw new Exception("Error al listar todos los pacientes", e);
        }
    }

    @Override
    public List<Cita> obtenerCitasPorPaciente(Long pacienteId) throws Exception {
        try {
            TypedQuery<Cita> query = em.createQuery(
                "SELECT c FROM Cita c WHERE c.paciente.id = :pacienteId", Cita.class
            );
            query.setParameter("pacienteId", pacienteId);
            return query.getResultList();
        } catch (Exception e) {
            throw new Exception("Error al obtener citas del paciente", e);
        }
    }
}
