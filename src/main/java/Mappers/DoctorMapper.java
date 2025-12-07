/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Mappers;

import DTO.DoctorDTO;
import Model.Cita;
import Model.Doctor;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author luisb
 */
public class DoctorMapper {

    // ------------------ Entidad → DTO ------------------
    public static DoctorDTO toDTO(Doctor doctor) {
        if (doctor == null) {
            return null;
        }

        DoctorDTO dto = new DoctorDTO();
        dto.setId(doctor.getId());
        dto.setNombre(doctor.getNombre());
        dto.setApellido(doctor.getApellido());
        dto.setDni(doctor.getDni());
        dto.setEmail(doctor.getEmail());
        dto.setEspecialidad(doctor.getEspecialidad());
        dto.setCedulaProfesional(doctor.getCedulaProfesional());

        // Solo guardar IDs de citas
        List<Long> ids = new ArrayList<>();
        if (doctor.getHistorialCitas() != null) {
            for (Cita c : doctor.getHistorialCitas()) {
                ids.add(c.getId());
            }
        }
        dto.setHistorialCitasIds(ids);

        return dto;
    }

    // ------------------ DTO → Entidad ------------------
    public static Doctor toEntity(DoctorDTO dto) {
        if (dto == null) {
            return null;
        }

        Doctor doctor = new Doctor();
        doctor.setId(dto.getId());
        doctor.setNombre(dto.getNombre());
        doctor.setApellido(dto.getApellido());
        doctor.setDni(dto.getDni());
        doctor.setEmail(dto.getEmail());
        doctor.setEspecialidad(dto.getEspecialidad());
        doctor.setCedulaProfesional(dto.getCedulaProfesional());

        // historialCitasIds NO se convierte a entidades aquí
        // porque eso implica consultas adicionales (DAO)
        // y los mappers no deben hacer consultas.
        doctor.setHistorialCitas(new ArrayList<>());

        return doctor;
    }

    // ------------------ Listado Entidad → DTO ------------------
    public static List<DoctorDTO> toDTOList(List<Doctor> doctores) {
        List<DoctorDTO> lista = new ArrayList<>();
        if (doctores == null) return lista;

        for (Doctor d : doctores) {
            lista.add(toDTO(d));
        }
        return lista;
    }

    // ------------------ Listado DTO → Entidad ------------------
    public static List<Doctor> toEntityList(List<DoctorDTO> doctoresDTO) {
        List<Doctor> lista = new ArrayList<>();
        if (doctoresDTO == null) return lista;

        for (DoctorDTO dto : doctoresDTO) {
            lista.add(toEntity(dto));
        }
        return lista;
    }
}