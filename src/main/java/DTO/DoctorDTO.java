/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DTO;

import java.util.List;

/**
 *
 * @author luisb
 */
public class DoctorDTO {

    private Long id;
    private String nombre;
    private String apellido;
    private String dni;
    private String email;
    private String especialidad;
    private String cedulaProfesional;

    private List<Long> historialCitasIds;
    
    public DoctorDTO(Long id, String nombre, String apellido, String dni,
                 String email, String especialidad, String cedulaProfesional,
                 List<Long> historialCitasIds) {
    this.id = id;
    this.nombre = nombre;
    this.apellido = apellido;
    this.dni = dni;
    this.email = email;
    this.especialidad = especialidad;
    this.cedulaProfesional = cedulaProfesional;
    this.historialCitasIds = historialCitasIds;
}
    
    public DoctorDTO() {
    }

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

    public String getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }

    public String getCedulaProfesional() {
        return cedulaProfesional;
    }

    public void setCedulaProfesional(String cedulaProfesional) {
        this.cedulaProfesional = cedulaProfesional;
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