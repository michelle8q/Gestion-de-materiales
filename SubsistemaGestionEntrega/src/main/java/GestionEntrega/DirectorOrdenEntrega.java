/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package GestionEntrega;

import dtos.AsignacionTransporteDTO;
import dtos.PedidoDTO;
import java.time.LocalTime;
import java.util.Date;
import java.util.List;

/**
 *
 * @author cinca
 */
public class DirectorOrdenEntrega {
    private IOrdenEntregaBuilder builder;
    
    public DirectorOrdenEntrega(IOrdenEntregaBuilder builder) {
        this.builder= builder;
    }
    
    public void cambiarBuilder(IOrdenEntregaBuilder builder){
        this.builder = builder;
    }
    
    public void construirOrdenProgramada(PedidoDTO pedido, List<AsignacionTransporteDTO> asignaciones, Date fecha, Date fechaEntrega, LocalTime horaInicio, LocalTime horaEntrega, String estado) {
        builder.reset();
        builder.conPedido(pedido);
        builder.conAsignaciones(asignaciones);
        builder.conFechas(fecha, fechaEntrega);
        builder.conHorario(horaInicio, horaInicio);
        builder.conEstado("PROGRAMADA");
    }
}
