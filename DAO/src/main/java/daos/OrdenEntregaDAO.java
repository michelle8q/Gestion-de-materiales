/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package daos;

import Entidades.OrdenEntrega;
import almacen.Almacen;
import excepciones.PersistenciaException;
import interfaces.IOrdenEntregaDAO;

/**
 *
 * @author cinca
 */
public class OrdenEntregaDAO implements IOrdenEntregaDAO {
        
    private static OrdenEntregaDAO instance;
    
    private OrdenEntregaDAO() {
        
    }
    
    public static OrdenEntregaDAO getInstance() {
        if(instance == null) {
            instance = new OrdenEntregaDAO();
        }
        return instance;
    }

    @Override
    public OrdenEntrega guardarOrdenEntrega(OrdenEntrega ordenEntrega) throws PersistenciaException {
        OrdenEntrega guadada = Almacen.guardarOrdenEntrega(ordenEntrega);
        if(guadada == null) {
            throw new PersistenciaException("No se pudo guardar el pedido");
        }
        return guadada;
    }    
    
}
