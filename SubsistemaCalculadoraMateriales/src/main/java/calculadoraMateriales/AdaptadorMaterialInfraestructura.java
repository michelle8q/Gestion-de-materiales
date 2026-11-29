/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package calculadoraMateriales;

import dto.DetallePaqueteInfraestructuraDTO;
import dto.MaterialCalculadoInfraestructuraDTO;
import dto.MaterialInfrastructuraDTO;
import dto.MaterialRequeridoDTO;
import dtos.DetallePaqueteDTO;
import dtos.MaterialDTO;
import java.math.BigDecimal;

/**
 *
 * @author Jorge
 */
public class AdaptadorMaterialInfraestructura {
    public DetallePaqueteInfraestructuraDTO convertirMaterialAInfraestructura(DetallePaqueteDTO detalle) {
        MaterialDTO material = detalle.getMaterial();
        return new DetallePaqueteInfraestructuraDTO(material.getIdMaterial(), material.getNombre(), (float) detalle.getCantidadMaterial(), material.getUnidadMedida());
    }

    public MaterialRequeridoDTO convertirMaterialANegocio(MaterialCalculadoInfraestructuraDTO material) {
        return new MaterialRequeridoDTO(material.getIdMaterial(), material.getNombreMaterial(), material.getCantidadNecesaria(), material.getUnidadMedida());
    }
}
