/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO.impl;

import DAO.IDoctorDAO;
import Model.Cita;
import Model.Doctor;
import config.EntityManagerUtil;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import java.util.List;
import java.util.Optional;

/**
 *
 * @author luisb
 */
public class DoctorDAO implements IDoctorDAO {

    private final EntityManager em;

    public DoctorDAO() {
        this.em = EntityManagerUtil.getEntityManager();
    }

    // CRUD Básico
    @Override
    public void guardar(Doctor doctor) throws Exception {
        try {
            em.getTransaction().begin();
            em.persist(doctor);
            em.getTransaction().commit();
        } catch (Exception e) {
            em.getTransaction().rollback();
            throw new Exception("Error al guardar el doctor", e);
        }
    }

    @Override
    public Optional<Doctor> buscarPorId(Long id) throws Exception {
        try {
            Doctor doctor = em.find(Doctor.class, id);
            return Optional.ofNullable(doctor);
        } catch (Exception e) {
            throw new Exception("Error al buscar el doctor por ID", e);
        }
    }

    @Override
    public void actualizar(Doctor doctor) throws Exception {
        try {
            em.getTransaction().begin();
            em.merge(doctor);
            em.getTransaction().commit();
        } catch (Exception e) {
            em.getTransaction().rollback();
            throw new Exception("Error al actualizar el doctor", e);
        }
    }

    @Override
    public void eliminar(Long id) throws Exception {
        try {
            Optional<Doctor> doctor = buscarPorId(id);
            if (doctor == null) return;

            em.getTransaction().begin();
            em.remove(doctor);
            em.getTransaction().commit();
        } catch (Exception e) {
            em.getTransaction().rollback();
            throw new Exception("Error al eliminar el doctor", e);
        }
    }

    @Override
    public List<Doctor> obtenerTodos() throws Exception {
        try {
            return em.createQuery("SELECT d FROM Doctor d", Doctor.class)
                     .getResultList();
        } catch (Exception e) {
            throw new Exception("Error al listar todos los doctores", e);
        }
    }

    @Override
    public List<Cita> obtenerCitasPorDoctor(Long doctorId) throws Exception {
        try {
            TypedQuery<Cita> query = em.createQuery(
                "SELECT c FROM Cita c WHERE c.doctor.id = :doctorId", Cita.class
            );
            query.setParameter("doctorId", doctorId);
            return query.getResultList();
        } catch (Exception e) {
            throw new Exception("Error al obtener citas del doctor", e);
        }
    }

    @Override
    public Optional<Doctor> buscarPorDni(String dni) throws Exception {
        try {
            TypedQuery<Doctor> query = em.createQuery(
                    "SELECT d FROM Doctor d WHERE d.dni = :dni", Doctor.class);
            query.setParameter("dni", dni);

            List<Doctor> resultados = query.getResultList();

            // Si no encontró, regresamos Optional vacío
            if (resultados.isEmpty()) {
                return Optional.empty();
            }

        return Optional.of(resultados.get(0));

    } catch (Exception e) {
        throw new Exception("Error al buscar doctor por DNI", e);
    }
    }

    
}
