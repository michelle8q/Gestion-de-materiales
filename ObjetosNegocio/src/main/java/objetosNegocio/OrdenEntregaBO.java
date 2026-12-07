/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package objetosNegocio;

import Entidades.OrdenEntrega;
import adapters.OrdenEntregaAdaptador;
import daos.OrdenEntregaDAO;
import dtos.OrdenEntregaDTO;
import excepciones.NegocioException;
import excepciones.PersistenciaException;
import interfaces.IOrdenEntregaBO;
import java.time.LocalTime;
import java.util.Date;
import java.util.List;

/**
 *
 * @author cinca
 */
public class OrdenEntregaBO implements IOrdenEntregaBO {
    private static OrdenEntregaBO instancia;
    private OrdenEntregaDAO ordenEntregaDAO = OrdenEntregaDAO.getInstance();
    
    private OrdenEntregaBO() {
        
    }
    
    public static OrdenEntregaBO getInstance() {
        if(instancia == null) {
            instancia = new OrdenEntregaBO();
        }
        return instancia;
    }

    @Override
    public OrdenEntregaDTO guardarOrdenEntrega(OrdenEntregaDTO ordenEntrega) throws NegocioException {
        try {
            OrdenEntrega guardada = ordenEntregaDAO.guardarOrdenEntrega(OrdenEntregaAdaptador.convertirAEntidad(ordenEntrega));
            return OrdenEntregaAdaptador.convertirADTO(guardada);
        } catch (PersistenciaException e) {
            throw new NegocioException(e.getMessage());
        }    
    }

    @Override
    public List<OrdenEntregaDTO> obtenerOrdenesEntrega() throws NegocioException {
        try { 
            return OrdenEntregaAdaptador.listaDTOS(ordenEntregaDAO.obtenerOrdenesEntrega());
        } catch (PersistenciaException e) {
            throw new NegocioException(e.getMessage());
        }    
    }

    @Override
    public List<OrdenEntregaDTO> obtenerOrdenesEnHorario(Date fecha, LocalTime horaInicio, LocalTime horaFin) throws NegocioException {
        try {
            List<OrdenEntrega> ordenes = ordenEntregaDAO.obtenerOrdenesEnHorario(fecha, horaInicio, horaFin);
            return OrdenEntregaAdaptador.listaDTOS(ordenes);
        } catch (PersistenciaException e) {
            throw new NegocioException(e.getMessage());
        }     
    }
    
}
