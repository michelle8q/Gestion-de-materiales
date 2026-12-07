/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package adapters;

import Entidades.Camionero;
import dtos.CamioneroDTO;
import java.util.ArrayList;
import java.util.List;



/**
 *
 * @author cinca
 */
public class CamioneroAdaptador {
    
    public static Camionero convertirAEntidad(CamioneroDTO camioneroDTO) {
        if (camioneroDTO == null) {
            return null;
        }
        
        return new Camionero(
                camioneroDTO.getIdCamionero(),
                camioneroDTO.getNombre(),
                camioneroDTO.getApellidoPaterno(),
                camioneroDTO.getApellidoMaterno()
        );
    }
    
    public static CamioneroDTO convertirADTO(Camionero camionero) {
        if (camionero == null) {
            return null;
        }
        
        return new CamioneroDTO(
                camionero.getIdCamionero(),
                camionero.getNombre(),
                camionero.getApellidoPaterno(),
                camionero.getApellidoMaterno()
        );
    }
    
    public static List<CamioneroDTO> listaDTOS(List<Camionero> camioneros) {
        List<CamioneroDTO> dtos = new ArrayList<>();
        
        for(int i= 0; i < camioneros.size(); i++) {
            dtos.add(convertirADTO(camioneros.get(i)));
        }
        
        return dtos;
    }
    
    public static List<Camionero> listaEntidades(List<CamioneroDTO> camioneros) {
        List<Camionero> entidades = new ArrayList<>();
        
        for(int i= 0; i < camioneros.size(); i++) {
            entidades.add(convertirAEntidad(camioneros.get(i)));
        }
        
        return entidades;
    }
 
}
