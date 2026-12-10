/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package interfaces;

import Entidades.Pedido;
import excepciones.PersistenciaException;
import java.util.List;

/**
 *
 * @author cinca
 */
public interface IPedidoDAO {
    Pedido guardarPedido(Pedido pedido)throws PersistenciaException; 
    Pedido consultarPedido(int idPedido) throws PersistenciaException;
    List<Pedido> consultarPedidoPorTelefono(String telefono) throws PersistenciaException;
    List<Pedido> consultarPedidosConfirmados() throws PersistenciaException;
    Pedido cambiarEstadoPedido(int idPedido, String estado) throws PersistenciaException;
}
