/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package objetosNegocio;

import Entidades.Direccion;
import adapters.DireccionAdaptador;
import almacen.Almacen;
import daos.DireccionDAO;
import dtos.DireccionDTO;
import excepciones.NegocioException;
import excepciones.PersistenciaException;
import interfaces.IDireccionBO;
import java.util.List;

/**
 *
 * @author cinca
 */
public class DireccionBO implements IDireccionBO {
    private static DireccionBO instancia;
    private DireccionDAO direccionDAO = DireccionDAO.getInstance();
    
    private DireccionBO() {
        
    }
    
    public static DireccionBO getInstance() {
        if(instancia == null) {
            instancia = new DireccionBO();
        }
        return instancia;
    }
    
    @Override
    public List<DireccionDTO> consultarDirecciones(int idCliente) throws NegocioException {
        try { 
            return DireccionAdaptador.listaDTOS(direccionDAO.consultarDirecciones(idCliente));
        } catch (PersistenciaException e) {
            throw new NegocioException(e.getMessage());
        }
    }    

    @Override
    public DireccionDTO guardarDireccion(int idCliente, DireccionDTO direccion) throws NegocioException {
        try {
            direccion.setIdCliente(idCliente);
            Direccion direccionAlmacenada = direccionDAO.guardarDireccion(idCliente, DireccionAdaptador.convertirAEntidad(direccion));
            return DireccionAdaptador.convertirADTO(direccionAlmacenada);
            
        } catch (PersistenciaException e) {
            throw new NegocioException(e.getMessage());
        }
    } 
}
