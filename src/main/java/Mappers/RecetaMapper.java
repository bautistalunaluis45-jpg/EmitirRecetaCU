/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Mappers;

import DTO.MedicamentoDTO;
import DTO.RecetaDTO;
import Model.Doctor;
import Model.Medicamento;
import Model.Paciente;
import Model.Receta;
import java.util.List;

/**
 *
 * @author luisb
 */
public class RecetaMapper {
    

    // ---- ENTITY → DTO ----
    public static RecetaDTO toDTO(Receta receta) {
        if (receta == null) return null;

        List<MedicamentoDTO> medicamentosDTO = receta.getMedicamentos()
                .stream()
                .map(MedicamentoMapper::toDTO)
                .toList();

        return new RecetaDTO(
                receta.getId(),

                // Doctor
                receta.getDoctor().getId(),
                receta.getDoctor().getNombre(),
                receta.getDoctor().getApellido(),

                // Paciente
                receta.getPaciente().getId(),
                receta.getPaciente().getNombre(),
                receta.getPaciente().getApellido(),

                // Fecha e indicaciones
                receta.getFechaEmision(),
                receta.getIndicacionesGenerales(),

                // Lista de medicamentos
                medicamentosDTO
        );
    }



    // ---- DTO → ENTITY ----
    public static Receta toEntity(RecetaDTO dto, Paciente paciente, Doctor doctor) {
        if (dto == null) return null;

        Receta receta = new Receta();
        receta.setId(dto.getId());
        receta.setPaciente(paciente);
        receta.setDoctor(doctor);
        receta.setFechaEmision(dto.getFechaEmision());
        receta.setIndicacionesGenerales(dto.getIndicacionesGenerales());

        List<Medicamento> medicamentos = dto.getMedicamentos()
                .stream()
                .map(MedicamentoMapper::toEntity)
                .toList();

        receta.setMedicamentos(medicamentos);

        return receta;
    }
}


    

