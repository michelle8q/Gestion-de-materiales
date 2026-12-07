/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package adapters;

import Entidades.Pedido;
import dtos.PedidoDTO;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author cinca
 */
public class PedidoAdaptador {
    
    public static Pedido covertirAEntidad(PedidoDTO pedidoDTO) {
        if (pedidoDTO == null) {
            return null;
        }
        
        return new Pedido(
                pedidoDTO.getIdPedido(),
                pedidoDTO.getFormaSuministro(),
                pedidoDTO.getFecha(),
                pedidoDTO.getEstado(),
                pedidoDTO.getTotal(),
                ClienteAdaptador.convertirAEntidad(pedidoDTO.getCliente()),
                DetallePedidoAdaptador.listaEntidades(pedidoDTO.getDetalles()),
                DireccionAdaptador.convertirAEntidad(pedidoDTO.getDireccion())
        );
    }
    
    public static PedidoDTO convertirADTO(Pedido pedido) {
        if (pedido == null) {
            return null;
        }
        
        return new PedidoDTO(
                pedido.getIdPedido(),
                pedido.getTipoEntrega(), 
                pedido.getFecha(),
                pedido.getEstado(),
                pedido.getTotal(),
                ClienteAdaptador.convertirADTO(pedido.getCliente()),
                DetallePedidoAdaptador.listaDTOS(pedido.getDetalles()),
                DireccionAdaptador.convertirADTO(pedido.getDireccion())

        );
        
    }
    
    public static List<PedidoDTO> listaDTOS(List<Pedido> pedidos) {
        List<PedidoDTO> dtos = new ArrayList<>();
        
        for(int i= 0; i < pedidos.size(); i++) {
            dtos.add(convertirADTO(pedidos.get(i)));
        }
        
        return dtos;
    }
    
}
