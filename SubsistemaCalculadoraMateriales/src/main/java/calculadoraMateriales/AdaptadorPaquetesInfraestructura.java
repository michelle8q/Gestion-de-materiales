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
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Jorge
 */
public class AdaptadorPaquetesInfraestructura {

    public AdaptadorPaquetesInfraestructura() {

    }

    public SolicitudCalculoPaqueteDTO convertirSolicitudAInfraestructura(PaqueteDTO paquete, float medidaSolicitada, List<DetallePaqueteInfraestructuraDTO> materiales) {
        return new SolicitudCalculoPaqueteDTO(paquete.getIdPaquete(), medidaSolicitada, paquete.getUnidadMedida(), materiales);
    }
}