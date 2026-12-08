/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dtos;

import java.time.LocalTime;
import java.util.Date;
import java.util.List;

/**
 *
 * @author cinca
 */
public class OrdenEntregaDTO {
    private int idOrdenEntrega;
    private PedidoDTO pedido;
    private CamionDTO camion;
    private CamioneroDTO camionero;
    private Date fecha;
    private Date fechaEntrega;
    private LocalTime horaInicio;
    private LocalTime horaEntrega;
    private DireccionDTO direccion;
    private String estado;

    public OrdenEntregaDTO(int idOrdenEntrega, PedidoDTO pedido, CamionDTO camion, CamioneroDTO camionero, Date fecha, Date fechaEntrega, LocalTime horaInicio, LocalTime horaEntrega, DireccionDTO direccion, String estado) {
        this.idOrdenEntrega = idOrdenEntrega;
        this.pedido = pedido;
        this.camion = camion;
        this.camionero = camionero;
        this.fecha = fecha;
        this.fechaEntrega = fechaEntrega;
        this.horaInicio = horaInicio;
        this.horaEntrega = horaEntrega;
        this.direccion = direccion;
        this.estado = estado;
    }

    public PedidoDTO getPedido() {
        return pedido;
    }

    public void setPedido(PedidoDTO pedido) {
        this.pedido = pedido;
    }

    public CamionDTO getCamion() {
        return camion;
    }

    public void setCamion(CamionDTO camion) {
        this.camion = camion;
    }

    public CamioneroDTO getCamionero() {
        return camionero;
    }

    public void setCamionero(CamioneroDTO camionero) {
        this.camionero = camionero;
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

    public DireccionDTO getDireccion() {
        return direccion;
    }

    public void setDireccion(DireccionDTO direccion) {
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
