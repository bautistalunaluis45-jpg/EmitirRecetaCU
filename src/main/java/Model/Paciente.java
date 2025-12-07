/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

/**
 *
 * @author luisb
 */

import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "pacientes")
public class Paciente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nombre", nullable = false, length = 50)
    private String nombre;

    @Column(name = "apellido", nullable = false, length = 50)
    private String apellido;

    @Column(name = "dni", nullable = false, unique = true, length = 20)
    private String dni;

    @Column(name = "email", length = 100)
    private String email;

    @Column(name = "fecha_nacimiento")
    private LocalDate fechaNacimiento;

    @Column(name = "tipo_sangre", length = 5)
    private String tipoSangre;

    @Column(name = "seguro_medico", length = 50)
    private String seguroMedico;

    @ElementCollection
    @CollectionTable(name = "paciente_citas_ids", joinColumns = @JoinColumn(name = "paciente_id"))
    @Column(name = "cita_id")
    private List<Long> historialCitasIds;

    // ------------------- Constructores -------------------
    public Paciente() {}

    public Paciente(String nombre, String apellido, String dni, String email,
                    LocalDate fechaNacimiento, String tipoSangre, String seguroMedico,
                    List<Long> historialCitasIds) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.dni = dni;
        this.email = email;
        this.fechaNacimiento = fechaNacimiento;
        this.tipoSangre = tipoSangre;
        this.seguroMedico = seguroMedico;
        this.historialCitasIds = historialCitasIds;
    }

    // ------------------- Getters y Setters -------------------
    public Long getId() { 
        return id; }
    
    public void setId(Long id) { 
        this.id = id; }

    public String getNombre() { 
        return nombre; }
    
    public void setNombre(String nombre) { 
        this.nombre = nombre; }

    public String getApellido() { 
        return apellido; }
    
    public void setApellido(String apellido) { 
        this.apellido = apellido; }

    public String getDni() { 
        return dni; }
    
    public void setDni(String dni) { 
        this.dni = dni; }

    public String getEmail() { 
        return email; }
    
    public void setEmail(String email) { 
        this.email = email; }

    public LocalDate getFechaNacimiento() { 
        return fechaNacimiento; }
    
    public void setFechaNacimiento(LocalDate fechaNacimiento) { 
        this.fechaNacimiento = fechaNacimiento; }

    public String getTipoSangre() { 
        return tipoSangre; }
    
    public void setTipoSangre(String tipoSangre) { 
        this.tipoSangre = tipoSangre; }

    public String getSeguroMedico() { 
        return seguroMedico; }
    public void setSeguroMedico(String seguroMedico) {
        this.seguroMedico = seguroMedico; }

    public List<Long> getHistorialCitasIds() { 
        return historialCitasIds; }
    
    public void setHistorialCitasIds(List<Long> historialCitasIds) { 
        this.historialCitasIds = historialCitasIds; }

    public String getNombreCompleto() { return nombre + " " + apellido; }
}

