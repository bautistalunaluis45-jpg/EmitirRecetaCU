/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DTO;

import Model.Presentacion;

/**
 *
 * @author luisb
 */
public class MedicamentoDTO {

    private Long id;
    private String nombre;
    private String sustancia;
    private String concentracion;
    private Presentacion presentacion; 

    public MedicamentoDTO() {}

    public MedicamentoDTO(Long id, String nombre, String sustancia,
                          String concentracion, Presentacion presentacion) {
        this.id = id;
        this.nombre = nombre;
        this.sustancia = sustancia;
        this.concentracion = concentracion;
        this.presentacion = presentacion;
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

    public String getSustancia() {
        return sustancia;
    }

    public void setSustancia(String sustancia) {
        this.sustancia = sustancia;
    }

    public String getConcentracion() {
        return concentracion;
    }

    public void setConcentracion(String concentracion) {
        this.concentracion = concentracion;
    }

    public Presentacion getPresentacion() {
        return presentacion;
    }

    public void setPresentacion(Presentacion presentacion) {
        this.presentacion = presentacion;
    }
}
