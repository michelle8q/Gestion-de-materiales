/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package GestionEntrega;

import dtos.AsignacionTransporteDTO;
import dtos.DireccionDTO;
import dtos.OrdenEntregaDTO;
import dtos.PedidoDTO;
import excepciones.GestionEntregaException;
import java.time.LocalTime;
import java.util.Date;
import java.util.List;

/**
 *
 * @author cinca
 */
public class OrdenEntregaBuilder implements IOrdenEntregaBuilder {
    private PedidoDTO pedido;
    private List<AsignacionTransporteDTO> asignaciones;
    private Date fecha;
    private Date fechaEntrega;
    private LocalTime horaInicio;
    private LocalTime horaEntrega;
    private String estado;
    private DireccionDTO direccion;
    
    @Override
    public void reset() {
        pedido = null;
        asignaciones = null;
        fecha = null;
        fechaEntrega = null;
        horaInicio = null;
        horaEntrega = null;
        estado = null;
        direccion = null;
    }

    @Override
    public void conPedido(PedidoDTO pedido) {
        this.pedido = pedido;
    }

    @Override
    public void conAsignaciones(List<AsignacionTransporteDTO> asignaciones) {
        this.asignaciones = asignaciones;
    }

    @Override
    public void conFechas(Date fecha, Date fechaEntrega) {
        this.fecha = fecha;
        this.fechaEntrega = fechaEntrega;
    }

    @Override
    public void conHorario(LocalTime horaInicio, LocalTime horaEntrega) {
        this.horaInicio = horaInicio;
        this.horaEntrega = horaEntrega;
    }

    @Override
    public void conEstado(String estado) {
        this.estado = estado;
    }
    
    @Override
    public void conDireccion(DireccionDTO direccion) {
        this.direccion = direccion;
    }    
    
    public OrdenEntregaDTO obtenerResultado() {
        if(pedido == null || asignaciones ==null || asignaciones.isEmpty() || horaInicio == null || fechaEntrega == null || horaEntrega ==null || direccion == null) {
            throw new GestionEntregaException("Faltan datos para crear la orden de entrega");
        }
   
        return new OrdenEntregaDTO(0, pedido, asignaciones, fecha, fechaEntrega, horaInicio, horaEntrega, direccion, estado);        
    }   
}
