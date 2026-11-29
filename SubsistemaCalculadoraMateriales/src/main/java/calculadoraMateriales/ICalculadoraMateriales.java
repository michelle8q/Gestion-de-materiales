/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package calculadoraMateriales;

import dto.MaterialRequeridoDTO;
import dto.SolicitudCalculoPaqueteDTO;
import dtos.PaqueteDTO;
import java.math.BigDecimal;
import java.util.List;

/**
 *
 * @author Jorge
 */
public interface ICalculadoraMateriales {
    List<MaterialRequeridoDTO> calcularMateriales(PaqueteDTO paquete, float medidaSolicitada);
}
