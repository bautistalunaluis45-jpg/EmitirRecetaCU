/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DTO;

import java.time.LocalDate;
import java.util.List;

/**
 *
 * @author luisb
 */
public class RecetaDTO {

    private Long id;

    // Doctor
    private Long doctorId;
    private String doctorNombre;
    private String doctorApellido;

    // Paciente
    private Long pacienteId;
    private String pacienteNombre;
    private String pacienteApellido;

    
    // Fecha
    private LocalDate fechaEmision;

    private String indicacionesGenerales;

    // Lista de detalles de medicamentos
    private List<MedicamentoDTO> medicamentos;

    
    
    
    public RecetaDTO() {}

    public RecetaDTO(Long id, Long doctorId, String doctorNombre, String doctorApellido,
                     Long pacienteId, String pacienteNombre, String pacienteApellido,
                     LocalDate fechaEmision,
                     String indicacionesGenerales,
                     List<MedicamentoDTO> medicamentos) {

        this.id = id;
        this.doctorId = doctorId;
        this.doctorNombre = doctorNombre;
        this.doctorApellido = doctorApellido;
        this.pacienteId = pacienteId;
        this.pacienteNombre = pacienteNombre;
        this.pacienteApellido = pacienteApellido;
        this.fechaEmision = fechaEmision;
        this.indicacionesGenerales = indicacionesGenerales;
        this.medicamentos = medicamentos;
    }

    public List<MedicamentoDTO> getMedicamentos() {
        return medicamentos;
    }

    public void setMedicamentos(List<MedicamentoDTO> medicamentos) {
        this.medicamentos = medicamentos;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getDoctorId() {
        return doctorId;
    }

    public void setDoctorId(Long doctorId) {
        this.doctorId = doctorId;
    }

    public String getDoctorNombre() {
        return doctorNombre;
    }

    public void setDoctorNombre(String doctorNombre) {
        this.doctorNombre = doctorNombre;
    }

    public String getDoctorApellido() {
        return doctorApellido;
    }

    public void setDoctorApellido(String doctorApellido) {
        this.doctorApellido = doctorApellido;
    }

    public Long getPacienteId() {
        return pacienteId;
    }

    public void setPacienteId(Long pacienteId) {
        this.pacienteId = pacienteId;
    }

    public String getPacienteNombre() {
        return pacienteNombre;
    }

    public void setPacienteNombre(String pacienteNombre) {
        this.pacienteNombre = pacienteNombre;
    }

    public String getPacienteApellido() {
        return pacienteApellido;
    }

    public void setPacienteApellido(String pacienteApellido) {
        this.pacienteApellido = pacienteApellido;
    }

    public LocalDate getFechaEmision() {
        return fechaEmision;
    }

    public void setFechaEmision(LocalDate fechaEmision) {
        this.fechaEmision = fechaEmision;
    }

    public String getIndicacionesGenerales() {
        return indicacionesGenerales;
    }

    public void setIndicacionesGenerales(String indicacionesGenerales) {
        this.indicacionesGenerales = indicacionesGenerales;
    }

  
    
    
    
}

