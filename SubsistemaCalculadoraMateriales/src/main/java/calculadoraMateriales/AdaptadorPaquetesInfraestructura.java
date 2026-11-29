/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package calculadoraMateriales;

import dto.DetallePaqueteInfraestructuraDTO;
import dto.MaterialCalculadoInfraestructuraDTO;
import dto.MaterialRequeridoDTO;
import dto.RespuestaCalculoPaqueteDTO;
import dto.SolicitudCalculoPaqueteDTO;
import dtos.DetallePaqueteDTO;
import dtos.PaqueteDTO;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Jorge
 */
public class AdaptadorPaquetesInfraestructura {
    private final AdaptadorMaterialInfraestructura adaptadorMaterial;

    public AdaptadorPaquetesInfraestructura() {
        adaptadorMaterial = new AdaptadorMaterialInfraestructura();
    }

    public SolicitudCalculoPaqueteDTO convertirSolicitudAInfraestructura(PaqueteDTO paquete, float medidaSolicitada) {
        if (paquete == null || paquete.getDetalles() == null) {
            throw new IllegalArgumentException("El paquete no es válido.");
        }

        List<DetallePaqueteInfraestructuraDTO> materiales = new ArrayList<>();

        for (DetallePaqueteDTO detalle : paquete.getDetalles()) {
            materiales.add(adaptadorMaterial.convertirMaterialAInfraestructura(detalle));
        }

        return new SolicitudCalculoPaqueteDTO(paquete.getIdPaquete(), medidaSolicitada, paquete.getUnidadMedida(), materiales);
    }

    public List<MaterialRequeridoDTO> convertirRespuestaANegocio(RespuestaCalculoPaqueteDTO respuesta) {
        List<MaterialRequeridoDTO> materiales = new ArrayList<>();

        for (MaterialCalculadoInfraestructuraDTO material : respuesta.getMaterialesCalculados()) {
            materiales.add(adaptadorMaterial.convertirMaterialANegocio(material));
        }

        return materiales;
    }
}