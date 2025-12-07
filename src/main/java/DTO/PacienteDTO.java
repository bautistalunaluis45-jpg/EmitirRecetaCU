/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DTO;

/**
 *
 * @author luisb
 */

import java.time.LocalDate;

import java.util.List;
import java.util.ArrayList;


public class PacienteDTO {

    private Long id;
    private String nombre;
    private String apellido;
    private String dni;
    private String email;
    private LocalDate fechaNacimiento;
    private String tipoSangre;
    private String seguroMedico;

    // Opcional: si quieres mostrar solo IDs de las citas en lugar de toda la entidad
    private List<Long> historialCitasIds;
        
    public PacienteDTO(Long id, String nombre, String apellido, String dni, String email,
                       LocalDate fechaNacimiento, String tipoSangre, String seguroMedico,
                       List<Long> historialCitasIds) {
        this.id = id;
        this.nombre = nombre;
        this.apellido = apellido;
        this.dni = dni;
        this.email = email;
        this.fechaNacimiento = fechaNacimiento;
        this.tipoSangre = tipoSangre;
        this.seguroMedico = seguroMedico;
        this.historialCitasIds = historialCitasIds;
    }

    
    public PacienteDTO() {
    }

    // Getters y Setters

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getDni() {
        return dni;
    }

    public void setDni(String dni) {
        this.dni = dni;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public LocalDate getFechaNacimiento() {
        return fechaNacimiento;
    }

    public void setFechaNacimiento(LocalDate fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }

    public String getTipoSangre() {
        return tipoSangre;
    }

    public void setTipoSangre(String tipoSangre) {
        this.tipoSangre = tipoSangre;
    }

    public String getSeguroMedico() {
        return seguroMedico;
    }

    public void setSeguroMedico(String seguroMedico) {
        this.seguroMedico = seguroMedico;
    }

    public List<Long> getHistorialCitasIds() {
        return historialCitasIds;
    }

    public void setHistorialCitasIds(List<Long> historialCitasIds) {
        this.historialCitasIds = historialCitasIds;
    }
    
    public String getNombreCompleto() {
        return nombre + " " + apellido;
    }
}
