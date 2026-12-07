/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package adapters;

import Entidades.Material;
import dtos.MaterialDTO;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author cinca
 */
public class MaterialAdaptador {
    
    public static Material convertirAEntidad(MaterialDTO materialDTO) {
        if(materialDTO == null) {
            return null;
        }
        
        return new Material(
                    materialDTO.getIdMaterial(),
                    materialDTO.getNombre(),
                    materialDTO.getMarca(),
                    materialDTO.getPrecioUnitario(),
                    materialDTO.getUnidadMedida(),               
                    materialDTO.getCantidadDisponible(),
                    materialDTO.getTipo(),
                    materialDTO.getPesoUnidad()
                   
        );
    }
    
    public static MaterialDTO convertirADTO(Material material) {
        if(material == null) {
            return null;
        }
        
        return new MaterialDTO (
                    material.getIdMaterial(),
                    material.getNombre(),
                    material.getMarca(),
                    material.getPrecioUnitario(),
                    material.getUnidadMedida(),
                    material.getCantidadDisponible(),
                    material.getTipo(),
                    material.getPesoUnidad()
        );
    }
    
    public static List<MaterialDTO> listaDTOS(List<Material> materiales) {
        List<MaterialDTO> dtos = new ArrayList<>();
        
        for(int i= 0; i < materiales.size(); i++) {
            dtos.add(convertirADTO(materiales.get(i)));
        }
        
        return dtos;
    }
}
