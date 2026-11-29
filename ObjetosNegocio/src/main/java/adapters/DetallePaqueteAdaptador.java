/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package adapters;

import Entidades.DetallePaquete;
import dtos.DetallePaqueteDTO;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author cinca
 */
public class DetallePaqueteAdaptador {
    
    public static DetallePaquete convertirAEntidad(DetallePaqueteDTO detallePaqueteDTO) {
        if (detallePaqueteDTO == null) {
            return null;
        }           
        return new DetallePaquete(
                MaterialAdaptador.convertirAEntidad(detallePaqueteDTO.getMaterial()),
                detallePaqueteDTO.getCantidadMaterial()
        );
    }
    
    public static DetallePaqueteDTO convertirADTO(DetallePaquete detallePaquete) {
        if (detallePaquete == null) {
            return null;
        }         

        return new DetallePaqueteDTO (
                MaterialAdaptador.convertirADTO(detallePaquete.getMaterial()),
                detallePaquete.getCantidadMaterial()
        );
    }
    
    public static List<DetallePaquete> listaEntidades(List<DetallePaqueteDTO> detallesPaquete) {
        List<DetallePaquete> entidades = new ArrayList<>();
        
        for(int i= 0; i < detallesPaquete.size(); i++) {
            entidades.add(convertirAEntidad(detallesPaquete.get(i)));
        }
        
        return entidades;
    }
    
    public static List<DetallePaqueteDTO> listaDTOS(List<DetallePaquete> detallesPaquete) {
        List<DetallePaqueteDTO> dtos = new ArrayList<>();
        
        for(int i= 0; i < detallesPaquete.size(); i++) {
            dtos.add(convertirADTO(detallesPaquete.get(i)));
        }
        
        return dtos;
    }
    
}
