/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Entidades;

import java.util.Date;
import java.util.List;

/**
 *
 * @author cinca
 */
public class Pedido {
    private int idPedido;
    private String tipoEntrega;
    private Date fecha;
    private String estado;
    private float total;
    private Cliente cliente;
    private List<DetallePedido> detalles;
    private Direccion direccion;

    public Pedido(int idPedido, String tipoEntrega, Date fecha, String estado, float total, Cliente cliente, List<DetallePedido> detalles, Direccion direccion) {
        this.idPedido = idPedido;
        this.tipoEntrega = tipoEntrega;
        this.fecha = fecha;
        this.estado = estado;
        this.total = total;
        this.cliente = cliente;
        this.detalles = detalles;
        this.direccion = direccion;
    }

    public int getIdPedido() {
        return idPedido;
    }

    public void setIdPedido(int idPedido) {
        this.idPedido = idPedido;
    }

    public String getTipoEntrega() {
        return tipoEntrega;
    }

    public void setTipoEntrega(String tipoEntrega) {
        this.tipoEntrega = tipoEntrega;
    }

    public Date getFecha() {
        return fecha;
    }

    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public float getTotal() {
        return total;
    }

    public void setTotal(float total) {
        this.total = total;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public List<DetallePedido> getDetalles() {
        return detalles;
    }

    public void setDetalles(List<DetallePedido> detalles) {
        this.detalles = detalles;
    }

    public Direccion getDireccion() {
        return direccion;
    }

    public void setDireccion(Direccion direccion) {
        this.direccion = direccion;
    }

    
}
