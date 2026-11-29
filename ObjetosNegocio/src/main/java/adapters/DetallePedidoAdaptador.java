/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package adapters;

import Entidades.DetallePedido;
import dtos.DetallePedidoDTO;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author cinca
 */
public class DetallePedidoAdaptador {
    
    public static DetallePedido convertirAEntidad(DetallePedidoDTO detallePedidoDTO) {
        if (detallePedidoDTO == null) {
            return null;
        }           
        return new DetallePedido(
                MaterialAdaptador.convertirAEntidad(detallePedidoDTO.getMaterial()),
                detallePedidoDTO.getCantidad(),
                detallePedidoDTO.getPrecioUnitario(),
                detallePedidoDTO.getImporte()
        );
    }
    
    public static DetallePedidoDTO convertirADTO(DetallePedido detallePedido) {
        if (detallePedido == null) {
            return null;
        }           
        return new DetallePedidoDTO (
                MaterialAdaptador.convertirADTO(detallePedido.getMaterial()),
                detallePedido.getCantidad(),
                detallePedido.getPrecioUnitario(),
                detallePedido.getImporte()
        );
    }
    
    public static List<DetallePedido> listaEntidades(List<DetallePedidoDTO> detallesPedido) {
        List<DetallePedido> entidades = new ArrayList<>();
        
        for(int i= 0; i < detallesPedido.size(); i++) {
            entidades.add(convertirAEntidad(detallesPedido.get(i)));
        }
        
        return entidades;
    }
    
    public static List<DetallePedidoDTO> listaDTOS(List<DetallePedido> detallesPedido) {
        List<DetallePedidoDTO> dtos = new ArrayList<>();
        
        for(int i= 0; i < detallesPedido.size(); i++) {
            dtos.add(convertirADTO(detallesPedido.get(i)));
        }
        
        return dtos;
    }
    
}