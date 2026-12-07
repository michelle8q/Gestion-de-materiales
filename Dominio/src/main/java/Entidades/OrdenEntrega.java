/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Entidades;

import java.time.LocalTime;
import java.util.Date;
import java.util.List;

/**
 *
 * @author cinca
 */
public class OrdenEntrega {
    private int idOrdenEntrega;
    private Pedido pedido;
    private List<Camion> camiones;
    private List<Camionero> camioneros;
    private Date fecha;
    private Date fechaEntrega;
    private LocalTime horaInicio;
    private LocalTime horaEntrega;
    private Direccion direccion;
    private String estado;

    public OrdenEntrega(int idOrdenEntrega,Pedido pedido, List<Camion> camiones, List<Camionero> camioneros, Date fecha, Date fechaEntrega, LocalTime horaInicio, LocalTime horaEntrega, Direccion direccion, String estado) {
        this.pedido = pedido;
        this.camiones = camiones;
        this.camioneros = camioneros;
        this.fecha = fecha;
        this.fechaEntrega = fechaEntrega;
        this.horaInicio = horaInicio;
        this.horaEntrega = horaEntrega;
        this.direccion = direccion;
        this.estado = estado;
        this.idOrdenEntrega = idOrdenEntrega;
    }

    public Pedido getPedido() {
        return pedido;
    }

    public void setPedido(Pedido pedido) {
        this.pedido = pedido;
    }

    public List<Camion> getCamiones() {
        return camiones;
    }

    public void setCamiones(List<Camion> camiones) {
        this.camiones = camiones;
    }

    public List<Camionero> getCamioneros() {
        return camioneros;
    }

    public void setCamioneros(List<Camionero> camioneros) {
        this.camioneros = camioneros;
    }

    public Date getFecha() {
        return fecha;
    }

    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }

    public Date getFechaEntrega() {
        return fechaEntrega;
    }

    public void setFechaEntrega(Date fechaEntrega) {
        this.fechaEntrega = fechaEntrega;
    }

    public LocalTime getHoraInicio() {
        return horaInicio;
    }

    public void setHoraInicio(LocalTime horaInicio) {
        this.horaInicio = horaInicio;
    }

    public LocalTime getHoraEntrega() {
        return horaEntrega;
    }

    public void setHoraEntrega(LocalTime horaEntrega) {
        this.horaEntrega = horaEntrega;
    }

    public Direccion getDireccion() {
        return direccion;
    }

    public void setDireccion(Direccion direccion) {
        this.direccion = direccion;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public int getIdOrdenEntrega() {
        return idOrdenEntrega;
    }

    public void setIdOrdenEntrega(int idOrdenEntrega) {
        this.idOrdenEntrega = idOrdenEntrega;
    }
    
    
}
