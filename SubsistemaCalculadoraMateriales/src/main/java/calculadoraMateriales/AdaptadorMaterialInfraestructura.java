/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package calculadoraMateriales;

import dto.DetallePaqueteInfraestructuraDTO;
import dto.MaterialCalculadoInfraestructuraDTO;
import dto.MaterialRequeridoDTO;
import dtos.DetallePaqueteDTO;

/**
 *
 * @author Jorge
 */
public class AdaptadorMaterialInfraestructura {
    public DetallePaqueteInfraestructuraDTO convertirMaterialAInfraestructura(DetallePaqueteDTO detalle, float medidaBase) {
        float cantidadPorUnidad = detalle.getCantidadMaterial() / medidaBase;
        
        return new DetallePaqueteInfraestructuraDTO(detalle.getMaterial().getIdMaterial(), detalle.getMaterial().getNombre(), cantidadPorUnidad, detalle.getMaterial().getUnidadMedida());
    }

    public MaterialRequeridoDTO convertirMaterialANegocio(MaterialCalculadoInfraestructuraDTO material) {
        return new MaterialRequeridoDTO(material.getIdMaterial(), material.getNombreMaterial(), material.getCantidadNecesaria(), material.getUnidadMedida());
    }
}
