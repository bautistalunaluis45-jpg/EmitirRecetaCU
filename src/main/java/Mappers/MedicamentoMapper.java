/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Mappers;

import DTO.MedicamentoDTO;
import Model.Medicamento;
import java.util.List;

/**
 *
 * @author luisb
 */
public class MedicamentoMapper {

    public MedicamentoMapper() {
    }
    
    

    // --------------------------
    //     ENTITY → DTO
    // --------------------------
    public static MedicamentoDTO toDTO(Medicamento entity) {
        if (entity == null) {
            return null;
        }

        return new MedicamentoDTO(
                entity.getId(),
                entity.getNombre(),
                entity.getSustancia(),
                entity.getConcentracion(),
                entity.getPresentacion()
        );
    }

    // --------------------------
    //     DTO → ENTITY
    // --------------------------
    public static Medicamento toEntity(MedicamentoDTO dto) {
        if (dto == null) {
            return null;
        }

        Medicamento entity = new Medicamento();

        entity.setId(dto.getId());
        entity.setNombre(dto.getNombre());
        entity.setSustancia(dto.getSustancia());
        entity.setConcentracion(dto.getConcentracion());
        entity.setPresentacion(dto.getPresentacion());

        return entity;
    }

    
    public static List<MedicamentoDTO> toDTOList(List<Medicamento> entities) {
        if (entities == null) {
            return null;
        }

        return entities.stream()
                .map(MedicamentoMapper::toDTO)
                .toList();
    }

    public static List<Medicamento> toEntityList(List<MedicamentoDTO> dtos) {
        if (dtos == null) {
            return null;
        }
        return dtos.stream()
                .map(MedicamentoMapper::toEntity)
                .toList();
    }}
