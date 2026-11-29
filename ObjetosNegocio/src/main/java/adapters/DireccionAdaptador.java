/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package adapters;

import Entidades.Direccion;
import dtos.DireccionDTO;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author cinca
 */
public class DireccionAdaptador {
    
    public static Direccion convertirAEntidad(DireccionDTO direccionDTO) {
        if(direccionDTO == null) {
            return null;
        }
        
        
        return new Direccion(
                    direccionDTO.getIdDireccion(),
                    direccionDTO.getIdCliente(),
                    direccionDTO.getCalle(),
                    direccionDTO.getColonia(),
                    direccionDTO.getNumero(),               
                    direccionDTO.getCp()                   
        );
    }
    
    public static DireccionDTO convertirADTO(Direccion direccion) {
        if(direccion == null) {
            return null;
        }
        
        return new DireccionDTO (
                    direccion.getIdDireccion(),
                    direccion.getIdCliente(),
                    direccion.getCalle(),
                    direccion.getColonia(),
                    direccion.getNumero(),               
                    direccion.getCp()                  
        );
    }
    
    public static List<DireccionDTO> listaDTOS(List<Direccion> direcciones) {
        List<DireccionDTO> dtos = new ArrayList<>();
        
        for(int i= 0; i < direcciones.size(); i++) {
            dtos.add(convertirADTO(direcciones.get(i)));
        }
        
        return dtos;
    }
}
