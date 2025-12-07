/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Mappers;

import DTO.PacienteDTO;
import Model.Paciente;
import java.util.List;
import java.util.stream.Collectors;

/**
 *
 * @author luisb
 */
public class PacienteMapper {
    public static PacienteDTO toDTO(Paciente entity) {
        if (entity == null) return null;

        return new PacienteDTO(
                entity.getId(),
                entity.getNombre(),
                entity.getApellido(),
                entity.getDni(),
                entity.getEmail(),
                entity.getFechaNacimiento(),
                entity.getTipoSangre(),
                entity.getSeguroMedico(),
                entity.getHistorialCitasIds()
        );
    }


    public static Paciente toEntity(PacienteDTO dto) {
        if (dto == null) return null;

        Paciente entity = new Paciente();

        entity.setId(dto.getId());
        entity.setNombre(dto.getNombre());
        entity.setApellido(dto.getApellido());
        entity.setDni(dto.getDni());
        entity.setEmail(dto.getEmail());
        entity.setFechaNacimiento(dto.getFechaNacimiento());
        entity.setTipoSangre(dto.getTipoSangre());
        entity.setSeguroMedico(dto.getSeguroMedico());
        entity.setHistorialCitasIds(dto.getHistorialCitasIds());

        return entity;
    }


    public static List<PacienteDTO> toDTOList(List<Paciente> entities) {
        if (entities == null) return null;

        return entities.stream()
                .map(PacienteMapper::toDTO)
                .collect(Collectors.toList());
    }

    public static List<Paciente> toEntityList(List<PacienteDTO> dtos) {
        if (dtos == null) return null;

        return dtos.stream()
                .map(PacienteMapper::toEntity)
                .collect(Collectors.toList());
    }
}
