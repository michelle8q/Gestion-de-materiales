/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dtos;

/**
 *
 * @author cinca
 */
public class PedidoSeleccionadoDTO {
    private PedidoDTO pedido;
    private float pesoTotal;

    public PedidoSeleccionadoDTO(PedidoDTO pedido, float pesoTotal) {
        this.pedido = pedido;
        this.pesoTotal = pesoTotal;
    }

    public PedidoDTO getPedido() {
        return pedido;
    }

    public void setPedido(PedidoDTO pedido) {
        this.pedido = pedido;
    }

    public float getPesoTotal() {
        return pesoTotal;
    }

    public void setPesoTotal(float pesoTotal) {
        this.pesoTotal = pesoTotal;
    }
    
    
}
