/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO.impl;

import DAO.IMedicamentoDAO;
import Model.Medicamento;
import config.EntityManagerUtil;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import java.util.List;

/**
 *
 * @author luisb
 */
public class MedicamentoDAO implements IMedicamentoDAO {

    private final EntityManager em;

    public MedicamentoDAO() {
        this.em = EntityManagerUtil.getEntityManager();
    }

    // CRUD básico
    @Override
    public void guardar(Medicamento medicamento) throws Exception {
        try {
            em.getTransaction().begin();
            em.persist(medicamento);
            em.getTransaction().commit();
        } catch (Exception e) {
            em.getTransaction().rollback();
            throw new Exception("Error al guardar el medicamento", e);
        }
    }

    @Override
    public Medicamento buscarPorId(Long id) throws Exception {
        try {
            return em.find(Medicamento.class, id);
        } catch (Exception e) {
            throw new Exception("Error al buscar el medicamento por ID", e);
        }
    }

    @Override
    public void actualizar(Medicamento medicamento) throws Exception {
        try {
            em.getTransaction().begin();
            em.merge(medicamento);
            em.getTransaction().commit();
        } catch (Exception e) {
            em.getTransaction().rollback();
            throw new Exception("Error al actualizar el medicamento", e);
        }
    }

    @Override
    public void eliminar(Long id) throws Exception {
        try {
            Medicamento medicamento = buscarPorId(id);
            if (medicamento == null) return;

            em.getTransaction().begin();
            em.remove(medicamento);
            em.getTransaction().commit();
        } catch (Exception e) {
            em.getTransaction().rollback();
            throw new Exception("Error al eliminar el medicamento", e);
        }
    }

    @Override
    public List<Medicamento> obtenerTodos() throws Exception {
        try {
            return em.createQuery("SELECT m FROM Medicamento m", Medicamento.class)
                     .getResultList();
        } catch (Exception e) {
            throw new Exception("Error al listar todos los medicamentos", e);
        }
    }

    // Consultas personalizadas
    @Override
    public List<Medicamento> buscarPorNombre(String nombre) throws Exception {
        try {
            TypedQuery<Medicamento> query = em.createQuery(
                "SELECT m FROM Medicamento m WHERE LOWER(m.nombre) LIKE LOWER(:nombre)", Medicamento.class
            );
            query.setParameter("nombre", "%" + nombre + "%");
            return query.getResultList();
        } catch (Exception e) {
            throw new Exception("Error al buscar medicamentos por nombre", e);
        }
    }    
}
    

