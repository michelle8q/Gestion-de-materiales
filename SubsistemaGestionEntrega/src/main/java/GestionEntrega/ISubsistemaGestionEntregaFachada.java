/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package GestionEntrega;

import dtos.CamionDTO;
import dtos.CamioneroDTO;
import dtos.OrdenEntregaDTO;
import dtos.PedidoDTO;
import dtos.PedidoSeleccionadoDTO;
import java.time.LocalTime;
import java.util.Date;
import java.util.List;

/**
 *
 * @author cinca
 */
public interface ISubsistemaGestionEntregaFachada {
    List<PedidoDTO> obtenerPedidoSinEntregaProgramada();
    float agregarCamionSeleccionado(int idCamion);
    float quitarCamionSeleccionado(int idCamion);
    OrdenEntregaDTO confirmarOrdenEntrega(PedidoDTO pedido, List<CamionDTO> camiones, Date fecha, LocalTime horaInicio, Date fechaEntrega, LocalTime horaEntrega, float pesoTotal);
    List<CamionDTO> obtenerCamionesLibres(Date fecha, LocalTime horaInicio, LocalTime horaFin);
    PedidoSeleccionadoDTO seleccionarPedido(int idPedido);
    List<CamioneroDTO> obtenerCamioneros(Date fecha, LocalTime horaInicio, LocalTime horaFin);
    PedidoDTO buscarPedidoPorTelefono(String telefono);
    CamioneroDTO asignarCamionero(int idCamion);
}
