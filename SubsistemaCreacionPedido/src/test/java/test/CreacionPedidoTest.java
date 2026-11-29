/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package test;

import creacionPedido.GestorCotizacion;
import dtos.CotizacionDTO;
import dtos.PropuestaMaterialesDTO;
import excepciones.CreacionPedidoException;
import java.util.ArrayList;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;

/**
 *
 * @author cinca
 */
public class CreacionPedidoTest {
   
    private GestorCotizacion gestor;
    private PropuestaMaterialesDTO propuestaActual;
    private CotizacionDTO cotizacion;
    
    public CreacionPedidoTest() {
    }
    
    @BeforeEach
    public void setUp() {
        gestor = new GestorCotizacion();
        propuestaActual = new PropuestaMaterialesDTO(1000f, 0, new ArrayList<>());
        cotizacion = gestor.generarCotizacion(propuestaActual, "DOMICILIO");
    }

    @Test
    public void generarCotizacionADomicilioTest() {
        assertNotNull(cotizacion);   
        validarImportesValidosADomicilioTest();
        validarFechasValidasDomicilioTest();       
    }
    
    @Test
    public void generarCotizacionRecogerEnTiendaTest() {
        cotizacion = gestor.generarCotizacion(propuestaActual, "TIENDA");
        assertNotNull(cotizacion);   
        validarImportesValidosRecogerTiendaTest();
        validarFechasValidasTiendaTest();       
    }
    
    
    @Test
    public void validarImportesValidosADomicilioTest() {
        
        assertEquals(1000f, cotizacion.getSubtotal(), 0.01f);
        assertEquals(160f, cotizacion.getImpuesto(), 0.01f);
        assertEquals(100f, cotizacion.getCostoEnvio(), 0.01f);
        assertEquals(1260f, cotizacion.getTotal(), 0.01f);   
    }
    
    @Test
    public void validarImportesValidosRecogerTiendaTest() {
        cotizacion = gestor.generarCotizacion(propuestaActual, "TIENDA");
        assertEquals(1000f, cotizacion.getSubtotal(), 0.01f);
        assertEquals(160f, cotizacion.getImpuesto(), 0.01f);
        assertEquals(0f, cotizacion.getCostoEnvio(), 0.01f);
        assertEquals(1160f, cotizacion.getTotal(), 0.01f);   
    }
    
    @Test
    public void validarFechasValidasDomicilioTest() {
        assertNotNull(cotizacion.getFechaEntrega()); 
        assertNull(cotizacion.getFechaLimite());
    }
    
    
    public void validarFechasValidasTiendaTest() {
        assertNotNull(cotizacion.getFechaEntrega()); 
        assertNotNull(cotizacion.getFechaLimite());
    }
    
    @Test
    public void generarCotizacionPropuestaVaciaTest() {
        assertThrows(CreacionPedidoException.class, ()-> {
            gestor.generarCotizacion(null, "DOMICILIO");
        });
    }
    
    @Test
    public void generarCotizacionTipoEntregaNoValidoTest() {
        assertThrows(CreacionPedidoException.class, ()-> {
            gestor.generarCotizacion(null, "AVION");
        });
    }
    
    @Test
    public void generarCotizacionTipoEntregaVacioTest() {
        assertThrows(CreacionPedidoException.class, ()-> {
            gestor.generarCotizacion(propuestaActual, null);
        });
    }
    
    @Test
    public void obtenerCotizacionActualValidaTest() {
        gestor.generarCotizacion(propuestaActual, "DOMICILIO");
        assertNotNull(gestor.obtenerCotizacionActual());
        
    }
}
