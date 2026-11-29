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
public class CalculadoraMaterialesFachada implements ICalculadoraMateriales {
    private final AdaptadorPaquetesInfraestructura adaptadorPaquetes;
    private final AdaptadorMaterialInfraestructura adaptadorMaterial;
    private final ClienteAPI clienteAPI;

    public CalculadoraMaterialesFachada() {
        adaptadorPaquetes = new AdaptadorPaquetesInfraestructura();
        adaptadorMaterial = new AdaptadorMaterialInfraestructura();
        clienteAPI = new ClienteAPI();
    }

    @Override
    public List<MaterialRequeridoDTO> calcularMateriales(PaqueteDTO paquete, float medidaSolicitada) {

        // Convertir los materiales del paquete a infraestructura.
        List<DetallePaqueteInfraestructuraDTO> materialesInfraestructura = new ArrayList<>();

        for (DetallePaqueteDTO detalle : paquete.getDetalles()) {
            DetallePaqueteInfraestructuraDTO material = adaptadorMaterial.convertirMaterialAInfraestructura(detalle, paquete.getMedida());
            materialesInfraestructura.add(material);
        }

        SolicitudCalculoPaqueteDTO solicitud = adaptadorPaquetes.convertirSolicitudAInfraestructura(paquete, medidaSolicitada, materialesInfraestructura);

        // Comunicarse con la API.
        RespuestaCalculoPaqueteDTO respuesta = clienteAPI.calcularMateriales(solicitud);

        // Convertir los materiales de la respuesta a DTO de negocio.
        List<MaterialRequeridoDTO> materialesNegocio = new ArrayList<>();

        for (MaterialCalculadoInfraestructuraDTO material : respuesta.getMaterialesCalculados()) {
            MaterialRequeridoDTO materialNegocio = adaptadorMaterial.convertirMaterialANegocio(material);
            materialesNegocio.add(materialNegocio);
        }

        return materialesNegocio;
    }
    
}