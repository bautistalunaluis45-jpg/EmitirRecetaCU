/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO.impl;

import DAO.IRecetaDAO;
import Model.Receta;
import config.EntityManagerUtil;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import java.util.List;

/**
 *
 * @author luisb
 */
public class RecetaDAO implements IRecetaDAO {

    private final EntityManager em;

    public RecetaDAO() {
        this.em = EntityManagerUtil.getEntityManager();
    }

    @Override
    public void guardar(Receta receta) throws Exception {
        try {
            em.getTransaction().begin();
            em.persist(receta);
            em.getTransaction().commit();
        } catch (Exception e) {
            em.getTransaction().rollback();
            throw new Exception(e.getMessage(), e);
        }
    }

    @Override
    public Receta buscarPorId(Long id) throws Exception {
        try {
            return em.find(Receta.class, id);
        } catch (Exception e) {
            throw new Exception("Error al buscar la receta por ID", e);
        }
    }

    @Override
    public List<Receta> listarTodas() throws Exception {
        try {
            return em.createQuery("SELECT r FROM Receta r", Receta.class).getResultList();
        } catch (Exception e) {
            throw new Exception("Error al listar recetas", e);
        }
    }

    @Override
    public void actualizar(Receta receta) throws Exception {
        try {
            em.getTransaction().begin();
            em.merge(receta);
            em.getTransaction().commit();
        } catch (Exception e) {
            em.getTransaction().rollback();
            throw new Exception("Error al actualizar la receta", e);
        }
    }

    @Override
    public void eliminar(Long id) throws Exception {
        try {
            Receta receta = buscarPorId(id);
            if (receta == null) return;

            em.getTransaction().begin();
            em.remove(receta);
            em.getTransaction().commit();
        } catch (Exception e) {
            em.getTransaction().rollback();
            throw new Exception("Error al eliminar la receta", e);
        }
    }

    @Override
    public List<Receta> buscarPorPaciente(Long pacienteId) throws Exception {
        try {
            TypedQuery<Receta> query = em.createQuery(
                "SELECT r FROM Receta r WHERE r.paciente.id = :pacienteId", Receta.class
            );
            query.setParameter("pacienteId", pacienteId);
            return query.getResultList();
        } catch (Exception e) {
            throw new Exception("Error al buscar recetas por paciente", e);
        }
    }

    @Override
    public List<Receta> buscarPorDoctor(Long doctorId) throws Exception {
        try {
            TypedQuery<Receta> query = em.createQuery(
                "SELECT r FROM Receta r WHERE r.doctor.id = :doctorId", Receta.class
            );
            query.setParameter("doctorId", doctorId);
            return query.getResultList();
        } catch (Exception e) {
            throw new Exception("Error al buscar recetas por doctor", e);
        }
    }

    @Override
    public Receta buscarPorCita(Long citaId) throws Exception {
        try {
            TypedQuery<Receta> query = em.createQuery(
                "SELECT r FROM Receta r WHERE r.cita.id = :citaId", Receta.class
            );
            query.setParameter("citaId", citaId);
            return query.getSingleResult();
        } catch (Exception e) {
            return null; 
        }
    }
}
    
