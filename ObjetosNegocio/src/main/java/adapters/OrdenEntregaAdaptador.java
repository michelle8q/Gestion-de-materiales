/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package adapters;

import Entidades.OrdenEntrega;
import dtos.OrdenEntregaDTO;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author cinca
 */
public class OrdenEntregaAdaptador {
    public static OrdenEntrega convertirAEntidad(OrdenEntregaDTO ordenEntregaDTO) {
        if (ordenEntregaDTO == null) {
            return null;
        }
        
        return new OrdenEntrega(
                ordenEntregaDTO.getIdOrdenEntrega(),
                PedidoAdaptador.covertirAEntidad(ordenEntregaDTO.getPedido()),
                CamionAdaptador.convertirAEntidad(ordenEntregaDTO.getCamion()),
                CamioneroAdaptador.convertirAEntidad(ordenEntregaDTO.getCamionero()),
                ordenEntregaDTO.getFecha(),
                ordenEntregaDTO.getFechaEntrega(),
                ordenEntregaDTO.getHoraInicio(),
                ordenEntregaDTO.getHoraEntrega(),
                DireccionAdaptador.convertirAEntidad(ordenEntregaDTO.getDireccion()),
                ordenEntregaDTO.getEstado()
        
        );
    }
    
    public static OrdenEntregaDTO convertirADTO(OrdenEntrega ordenEntrega) {
        if (ordenEntrega == null) {
            return null;
        }
        
        return new OrdenEntregaDTO(
                ordenEntrega.getIdOrdenEntrega(),
                PedidoAdaptador.convertirADTO(ordenEntrega.getPedido()),
                CamionAdaptador.convertirADTO(ordenEntrega.getCamion()),
                CamioneroAdaptador.convertirADTO(ordenEntrega.getCamionero()),
                ordenEntrega.getFecha(),
                ordenEntrega.getFechaEntrega(),
                ordenEntrega.getHoraInicio(),
                ordenEntrega.getHoraEntrega(),
                DireccionAdaptador.convertirADTO(ordenEntrega.getDireccion()),
                ordenEntrega.getEstado()
        );
    }
    
    public static List<OrdenEntregaDTO> listaDTOS(List<OrdenEntrega> ordenes) {
        List<OrdenEntregaDTO> dtos = new ArrayList<>();
        
        for(int i= 0; i < ordenes.size(); i++) {
            dtos.add(convertirADTO(ordenes.get(i)));
        }
        
        return dtos;
    }
       
}
