/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package GestionEntrega;

import dtos.AsignacionTransporteDTO;
import dtos.DireccionDTO;
import dtos.PedidoDTO;
import java.time.LocalTime;
import java.util.Date;
import java.util.List;

/**
 *
 * @author cinca
 */
public interface IOrdenEntregaBuilder {
    void reset();
    void conPedido(PedidoDTO pedido);
    void conAsignaciones(List<AsignacionTransporteDTO> asignaciones);
    void conFechas(Date fecha, Date fechaEntrega);
    void conHorario(LocalTime horaInicio, LocalTime horaEntrega);
    void conEstado(String estado);
    void conDireccion(DireccionDTO direccion);
}
