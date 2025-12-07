/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Service;

import DTO.MedicamentoDTO;
import DTO.RecetaDTO;
import java.util.List;

/**
 *
 * @author luisb
 */
public interface IControlEmisionReceta {

    
     public RecetaDTO emitirReceta(Long pacienteId,
                         Long doctorId,
                         List<MedicamentoDTO> medicamentosDTO,
                         String indicaciones) throws Exception;
    
}
