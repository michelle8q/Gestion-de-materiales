/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package interfaces;


import dtos.PedidoDTO;
import excepciones.NegocioException;
import java.util.List;

/**
 * Interfaz/Contrato de pedidoBo.
 * @author cinca
 */
public interface IPedidoBO {
    PedidoDTO guardarPedido(PedidoDTO pedido) throws NegocioException;
    PedidoDTO consultarPedido(int idPedido) throws NegocioException;
    List<PedidoDTO> consultarPedidosConfirmados() throws NegocioException;
    Boolean guardarPedidoProgramado(int idPedido, String estado) throws NegocioException;
    List<PedidoDTO> consultarPedidoPorTelefono(String telefono) throws NegocioException;
}
