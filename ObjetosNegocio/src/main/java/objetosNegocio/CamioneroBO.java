/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package objetosNegocio;

import Entidades.Camionero;
import adapters.CamioneroAdaptador;
import daos.CamioneroDAO;
import dtos.CamioneroDTO;
import excepciones.NegocioException;
import excepciones.PersistenciaException;
import interfaces.ICamioneroBO;
import java.time.LocalTime;
import java.util.Date;
import java.util.List;

/**
 *
 * @author cinca
 */
public class CamioneroBO implements ICamioneroBO {
    
    private static CamioneroBO instancia;
    private CamioneroDAO camioneroDAO = CamioneroDAO.getInstance();
    
    private CamioneroBO() {       
    }
    
    public static CamioneroBO getInstance() {
        if(instancia == null) {
            instancia = new CamioneroBO();
        }
        
        return instancia;
    }
    
    @Override
    public List<CamioneroDTO> consultarCamioneros() throws NegocioException {
        try { 
            return CamioneroAdaptador.listaDTOS(camioneroDAO.obtenerCamioneros());
        } catch (PersistenciaException e) {
            throw new NegocioException(e.getMessage());
        }    
    }

    @Override
    public CamioneroDTO consultarCamioneroPorId(int idCamionero) throws NegocioException {
        try { 
            return CamioneroAdaptador.convertirADTO(camioneroDAO.obtenerCamioneroPorId(idCamionero));
        } catch (PersistenciaException e) {
            throw new NegocioException(e.getMessage());
        }        
    }

    @Override
    public List<CamioneroDTO> obtenerCamionerosLibres(Date fecha, LocalTime horaInicio, LocalTime horaFin) {
        try { 
            return CamioneroAdaptador.listaDTOS(camioneroDAO.obtenerCamionerosLibres(fecha, horaInicio, horaFin));
        } catch (PersistenciaException e) {
            throw new NegocioException(e.getMessage());
        }            
    }
    
}
