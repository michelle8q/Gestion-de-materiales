/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package adapters;

import Entidades.Camion;
import dtos.CamionDTO;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author cinca
 */
public class CamionAdaptador {
   public static Camion convertirAEntidad(CamionDTO camionDTO) {
        if (camionDTO == null) {
            return null;
        }
        
        return new Camion(
                camionDTO.getIdCamion(),
                camionDTO.getCapacidad()
        );
    }
    
    public static CamionDTO convertirADTO(Camion camion) {
        if (camion == null) {
            return null;
        }
        
        return new CamionDTO(
                camion.getIdCamion(),
                camion.getCapacidad()
        );
    }
    
    public static List<CamionDTO> listaDTOS(List<Camion> camiones) {
        List<CamionDTO> dtos = new ArrayList<>();
        
        for(int i= 0; i < camiones.size(); i++) {
            dtos.add(convertirADTO(camiones.get(i)));
        }
        
        return dtos;
    }
    
    public static List<Camion> listaEntidades(List<CamionDTO> camiones) {
        List<Camion> entidades = new ArrayList<>();
        
        for(int i= 0; i < camiones.size(); i++) {
            entidades.add(convertirAEntidad(camiones.get(i)));
        }
        
        return entidades;
    }
}
