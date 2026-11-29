/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package adapters;

import Entidades.Paquete;
import dtos.PaqueteDTO;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author cinca
 */
public class PaqueteAdaptador {
    
    public static Paquete convertirAEntidad(PaqueteDTO paqueteDTO) {
        if (paqueteDTO == null) {
            return null;
        }
        
        return new Paquete(
            paqueteDTO.getIdPaquete(),
            paqueteDTO.getDescripcion(),
            paqueteDTO.getMedida(),
            paqueteDTO.getUnidadMedida(),
            paqueteDTO.getTipoPaquete(),
            DetallePaqueteAdaptador.listaEntidades(paqueteDTO.getDetalles())
        );
    }
    
    public static PaqueteDTO convertirADTO(Paquete paquete) {
        if (paquete == null) {
            return null;
        }
        
        return new PaqueteDTO(
            paquete.getIdPaquete(),
            paquete.getDescripcion(),
            paquete.getMedida(),
            paquete.getUnidadMedida(),
            paquete.getTipoPaquete(),
            DetallePaqueteAdaptador.listaDTOS(paquete.getDetalles())
        );
    }

    public static List<PaqueteDTO> listaDTOS(List<Paquete> paquetes) {
       List<PaqueteDTO> dtos = new ArrayList<>();
        
        for(int i= 0; i < paquetes.size(); i++) {
            dtos.add(convertirADTO(paquetes.get(i)));
        }
        
        return dtos;   
    }
}
