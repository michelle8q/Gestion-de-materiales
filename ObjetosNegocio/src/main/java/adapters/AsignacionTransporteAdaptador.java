/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package adapters;

import Entidades.AsignacionTransporte;
import dtos.AsignacionTransporteDTO;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author cinca
 */
public class AsignacionTransporteAdaptador {
    public static AsignacionTransporte convertirAEntidad(AsignacionTransporteDTO asignacionDTO) {
        if(asignacionDTO == null) {
            return null;
        }
        
        return new AsignacionTransporte(               
                CamionAdaptador.convertirAEntidad(asignacionDTO.getCamion()),
                CamioneroAdaptador.convertirAEntidad(asignacionDTO.getCamionero())
              
        );
    }
    
    public static AsignacionTransporteDTO convertirADTO(AsignacionTransporte asignacion) {
        if(asignacion == null) {
            return null;
        }
        
        return new AsignacionTransporteDTO(               
                CamionAdaptador.convertirADTO(asignacion.getCamion()),
                CamioneroAdaptador.convertirADTO(asignacion.getCamionero())             
        );
    }
    
    public static List<AsignacionTransporte> listaEntidades(List<AsignacionTransporteDTO> asignaciones) {
        List<AsignacionTransporte> entidades = new ArrayList<>();
        for(int i = 0; i < asignaciones.size(); i++) {
            entidades.add(convertirAEntidad(asignaciones.get(i)));
        }
        
        return entidades;
    }
    
    public static List<AsignacionTransporteDTO> listaDTOS(List<AsignacionTransporte> asignaciones) {
        List<AsignacionTransporteDTO> entidades = new ArrayList<>();
        for(int i = 0; i < asignaciones.size(); i++) {
            entidades.add(convertirADTO(asignaciones.get(i)));
        }
        
        return entidades;
    }
}
