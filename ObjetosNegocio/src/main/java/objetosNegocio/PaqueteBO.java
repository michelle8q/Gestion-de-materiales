/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package objetosNegocio;

import adapters.PaqueteAdaptador;
import almacen.Almacen;
import daos.PaqueteDAO;
import dtos.PaqueteDTO;
import excepciones.NegocioException;
import excepciones.PersistenciaException;
import interfaces.IPaqueteBO;
import java.util.List;

/**
 * Objeto negocio que usa AlmacenTemporal temporalmente.
 * @author cinca
 */
public class PaqueteBO implements IPaqueteBO {
    
    private static PaqueteBO instancia;
    private PaqueteDAO paqueteDAO = PaqueteDAO.getInstance();
    
    private PaqueteBO() {
        
    }
    
    public static PaqueteBO getInstance() {
        if(instancia == null) {
            instancia = new PaqueteBO();
        }
        return instancia;
    }
    
    @Override
    public List<PaqueteDTO> obtenerPaquetes() {
        try { 
            return PaqueteAdaptador.listaDTOS(paqueteDAO.obtenerPaquetes());
        } catch (PersistenciaException e) {
            throw new NegocioException(e.getMessage());
        }
    }
    
}
