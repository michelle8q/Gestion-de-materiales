/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package service;

import dto.DetalleMaterialDTO;
import dto.MaterialCalculadoDTO;
import dto.RespuestaCalculoDTO;
import dto.SolicitudCalculoDTO;
import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Service;

/**
 *
 * @author ACER
 */
@Service
public class CalculadoraService {

    public RespuestaCalculoDTO calcularMateriales(SolicitudCalculoDTO solicitud) {

        if (solicitud == null) {
            throw new IllegalArgumentException(
                    "La solicitud no puede estar vacía.");
        }

        float medida = solicitud.getMedidaSolicitada();

        if (!Float.isFinite(medida) || medida <= 0) {
            throw new IllegalArgumentException(
                    "La medida solicitada debe ser mayor que cero.");
        }

        if (solicitud.getMateriales() == null
                || solicitud.getMateriales().isEmpty()) {

            throw new IllegalArgumentException(
                    "El paquete debe contener materiales.");
        }

        List<MaterialCalculadoDTO> resultados = new ArrayList<>();

        for (DetalleMaterialDTO detalle : solicitud.getMateriales()) {

            if (detalle == null) {
                throw new IllegalArgumentException("La lista contiene un material inválido.");
            }
            
            float cantidadPorUnidad = detalle.getCantidadPorUnidad();

            if (!Float.isFinite(cantidadPorUnidad)
                    || cantidadPorUnidad < 0) {

                throw new IllegalArgumentException(
                        "La cantidad por unidad no puede ser negativa.");
            }

            float cantidadNecesaria = cantidadPorUnidad * medida;

            MaterialCalculadoDTO materialCalculado =
                    new MaterialCalculadoDTO(
                            detalle.getIdMaterial(),
                            detalle.getNombreMaterial(),
                            cantidadNecesaria,
                            detalle.getUnidadMedida()
                    );

            resultados.add(materialCalculado);
        }

        return new RespuestaCalculoDTO(
                solicitud.getIdPaquete(),
                medida,
                solicitud.getUnidadMedida(),
                resultados
        );
    }
}