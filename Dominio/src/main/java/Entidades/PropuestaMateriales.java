/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Entidades;

import java.util.List;

/**
 *
 * @author cinca
 */
public class PropuestaMateriales {
    private int idPropuesta;
    private Cliente cliente;
    private String estado;
    private float subtotal;
    private int cantidadTotalProductos;
    private List<DetallePropuesta> detalles;

    public PropuestaMateriales(float subtotal, int cantidadTotalProductos, List<DetallePropuesta> detalles) {
        this.subtotal = subtotal;
        this.cantidadTotalProductos = cantidadTotalProductos;
        this.detalles = detalles;
    }

    public PropuestaMateriales(Cliente cliente, String estado, float subtotal, int cantidadTotalProductos) {
        this.cliente = cliente;
        this.estado = estado;
        this.subtotal = subtotal;
        this.cantidadTotalProductos = cantidadTotalProductos;
    }
    
    

    public int getIdPropuesta() {
        return idPropuesta;
    }

    public void setIdPropuesta(int idPropuesta) {
        this.idPropuesta = idPropuesta;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public float getSubtotal() {
        return subtotal;
    }

    public void setSubtotal(float subtotal) {
        this.subtotal = subtotal;
    }

    public int getCantidadTotalProductos() {
        return cantidadTotalProductos;
    }

    public void setCantidadTotalProductos(int cantidadTotalProductos) {
        this.cantidadTotalProductos = cantidadTotalProductos;
    }

    public List<DetallePropuesta> getDetalles() {
        return detalles;
    }

    public void setDetalles(List<DetallePropuesta> detalles) {
        this.detalles = detalles;
    }
    
    
}
