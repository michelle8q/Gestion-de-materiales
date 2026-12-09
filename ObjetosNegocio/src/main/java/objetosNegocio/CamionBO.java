/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package objetosNegocio;

import adapters.CamionAdaptador;
import daos.CamionDAO;
import dtos.CamionDTO;
import excepciones.NegocioException;
import excepciones.PersistenciaException;
import interfaces.ICamionBO;
import java.time.LocalTime;
import java.util.Date;
import java.util.List;

/**
 *
 * @author cinca
 */
public class CamionBO implements ICamionBO {
    private static CamionBO instancia;
    private CamionDAO camionDAO = CamionDAO.getInstance();
    
    private CamionBO() {       
    }
    
    public static CamionBO getInstance() {
        if(instancia == null) {
            instancia = new CamionBO();
        }
        
        return instancia;
    }
    @Override
    public List<CamionDTO> consultarCamiones() throws NegocioException {
        try { 
            return CamionAdaptador.listaDTOS(camionDAO.consultarCamiones());
        } catch (PersistenciaException e) {
            throw new NegocioException(e.getMessage());
        }        
    }

    @Override
    public float consultarCapacidad(int idCamion) throws NegocioException {
        try { 
            return camionDAO.consultarCamionPorId(idCamion).getCapacidad();
        } catch (PersistenciaException e) {
            throw new NegocioException(e.getMessage());
        }     
    }

    @Override
    public CamionDTO consultarCamionPorId(int idCamion) throws NegocioException {
        try { 
            return CamionAdaptador.convertirADTO(camionDAO.consultarCamionPorId(idCamion));
        } catch (PersistenciaException e) {
            throw new NegocioException(e.getMessage());
        } 
    }

    @Override
    public List<CamionDTO> obtenerCamionesLibres(Date fecha, LocalTime horaInicio, LocalTime horaFin) {
       try { 
            return CamionAdaptador.listaDTOS(camionDAO.obtenerCamionesLibres(fecha, horaInicio, horaFin));
        } catch (PersistenciaException e) {
            throw new NegocioException(e.getMessage());
        }            
    }       
    
}
