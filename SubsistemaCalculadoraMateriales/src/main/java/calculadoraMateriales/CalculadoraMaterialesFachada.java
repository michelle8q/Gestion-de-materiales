/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package calculadoraMateriales;

import dto.MaterialRequeridoDTO;
import dto.RespuestaCalculoPaqueteDTO;
import dto.SolicitudCalculoPaqueteDTO;
import dtos.PaqueteDTO;
import java.math.BigDecimal;
import java.util.List;

/**
 *
 * @author Jorge
 */
public class CalculadoraMaterialesFachada implements ICalculadoraMateriales {
    private final AdaptadorPaquetesInfraestructura adaptadorPaquetes;
    private final ClienteAPI clienteAPI;

    public CalculadoraMaterialesFachada() {
        adaptadorPaquetes = new AdaptadorPaquetesInfraestructura();
        clienteAPI = new ClienteAPI();
    }

    @Override
    public List<MaterialRequeridoDTO> calcularMateriales(PaqueteDTO paquete, float medidaSolicitada) {
        SolicitudCalculoPaqueteDTO solicitud = adaptadorPaquetes.convertirSolicitudAInfraestructura(paquete, medidaSolicitada);
        RespuestaCalculoPaqueteDTO respuesta = clienteAPI.calcularMateriales(solicitud);
        return adaptadorPaquetes.convertirRespuestaANegocio(respuesta);
    }
}