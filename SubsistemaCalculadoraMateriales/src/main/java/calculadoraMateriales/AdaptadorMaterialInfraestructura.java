/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package calculadoraMateriales;

import dto.DetallePaqueteInfraestructuraDTO;
import dto.MaterialCalculadoInfraestructuraDTO;
import dto.MaterialRequeridoDTO;
import dtos.DetallePaqueteDTO;
import dtos.MaterialDTO;

/**
 *
 * @author Jorge
 */
public class AdaptadorMaterialInfraestructura {
    public DetallePaqueteInfraestructuraDTO convertirMaterialAInfraestructura(DetallePaqueteDTO detalle, float medidaBase) {
        if (detalle == null || detalle.getMaterial() == null) {
            throw new IllegalArgumentException("El detalle del paquete no es válido.");
        }

        if (medidaBase <= 0) {
            throw new IllegalArgumentException("La medida base debe ser mayor que cero.");
        }

        MaterialDTO material = detalle.getMaterial();
        float cantidadPorUnidad = detalle.getCantidadMaterial() / medidaBase;
        return new DetallePaqueteInfraestructuraDTO(material.getIdMaterial(), material.getNombre(), cantidadPorUnidad, material.getUnidadMedida());
    }

    public MaterialRequeridoDTO convertirMaterialANegocio(MaterialCalculadoInfraestructuraDTO material) {
        return new MaterialRequeridoDTO(material.getIdMaterial(), material.getNombreMaterial(), material.getCantidadNecesaria(), material.getUnidadMedida());
    }
}
