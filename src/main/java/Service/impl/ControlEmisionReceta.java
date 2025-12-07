/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Service.impl;

import DAO.IDoctorDAO;
import DAO.IMedicamentoDAO;
import DAO.IPacienteDAO;
import DAO.IRecetaDAO;
import DAO.impl.DoctorDAO;
import DAO.impl.MedicamentoDAO;
import DAO.impl.PacienteDAO;
import DAO.impl.RecetaDAO;
import DTO.MedicamentoDTO;
import DTO.RecetaDTO;
import Mappers.MedicamentoMapper;
import Mappers.RecetaMapper;
import Model.Cita;
import Model.Doctor;
import Model.Medicamento;
import Model.Paciente;
import Model.Receta;
import Service.IControlEmisionReceta;
import config.EntityManagerUtil;
import jakarta.persistence.EntityManager;
import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

/**
 *
 * @author luisb
 */
public class ControlEmisionReceta implements IControlEmisionReceta {
    
    private final EntityManager em;
    private final IPacienteDAO pacienteDAO;
    private final IDoctorDAO doctorDAO;
    private final IRecetaDAO recetaDAO;
    private final IMedicamentoDAO medicamentoDAO;

    public ControlEmisionReceta() {
        this.pacienteDAO = new PacienteDAO();
        this.doctorDAO = new DoctorDAO();
        this.recetaDAO = new RecetaDAO();
        this.medicamentoDAO = new MedicamentoDAO();
        this.em = EntityManagerUtil.getEntityManager();
    }
    
    
    
    
    
    @Override
    public RecetaDTO emitirReceta(Long pacienteId, Long doctorId, List<MedicamentoDTO> medicamentosDTO, String indicaciones) throws Exception {
        
         if (pacienteId == null) {
        throw new IllegalArgumentException("El ID del paciente es obligatorio.");
        }
         
        if (doctorId == null) {
            throw new IllegalArgumentException("El ID del doctor es obligatorio.");
        }

        if (medicamentosDTO == null || medicamentosDTO.isEmpty()) {
            throw new IllegalArgumentException("La receta debe contener al menos un medicamento.");
        }

        EntityManager emLocal = this.em;
        try {
            emLocal.getTransaction().begin();

            Paciente paciente = emLocal.find(Paciente.class, pacienteId);
            if (paciente == null) throw new Exception("Paciente no encontrado.");

            Doctor doctor = emLocal.find(Doctor.class, doctorId);
            if (doctor == null) throw new Exception("Doctor no encontrado.");

            Receta receta = new Receta();
            receta.setPaciente(paciente);
            receta.setDoctor(doctor);
            receta.setFechaEmision(LocalDate.now());
            receta.setIndicacionesGenerales(indicaciones);

            for (MedicamentoDTO dto : medicamentosDTO) {
                if (dto.getId() == null) throw new Exception("Medicamento sin ID en DTO");
                Medicamento med = emLocal.find(Medicamento.class, dto.getId());
                if (med == null) throw new Exception("Medicamento no encontrado (id=" + dto.getId() + ")");
                receta.getMedicamentos().add(med);
            }

            emLocal.persist(receta);

            emLocal.getTransaction().commit();

            return RecetaMapper.toDTO(receta);
        } catch (Exception ex) {
            if (emLocal.getTransaction().isActive()) emLocal.getTransaction().rollback();
            throw ex;
}}}
