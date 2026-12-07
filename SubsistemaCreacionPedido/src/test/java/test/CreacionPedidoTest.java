/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package test;

import creacionPedido.GestorCotizacion;
import creacionPedido.GestorPedido;
import dtos.ClienteDTO;
import dtos.CotizacionDTO;
import dtos.DetallePropuestaDTO;
import dtos.DireccionDTO;
import dtos.MaterialDTO;
import dtos.PedidoDTO;
import dtos.PropuestaMaterialesDTO;
import excepciones.CreacionPedidoException;
import gestionInventario.GestionInventarioFachada;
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
    private GestorPedido gestorPedido;
    private PedidoDTO pedido;
    
    public CreacionPedidoTest() {
    }
    
    @BeforeEach
    public void setUp() {
        gestor = new GestorCotizacion();
        propuestaActual = new PropuestaMaterialesDTO(1000f, 0, new ArrayList<>());
        gestorPedido = new GestorPedido();
        
        ClienteDTO cliente = new ClienteDTO(1, "Michelle", "Castillo", "Vizcarra", "1234567890");  
        MaterialDTO material = new MaterialDTO(1, "Block de construccion", "cualquiera", 12f, "pieza", 500, "Block", 12f);
        
        propuestaActual.setCliente(cliente);
        propuestaActual.getDetalles().add(new DetallePropuestaDTO(material, 2, 12f));        
        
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
    
    @Test
    public void almacenarPedidoTest() {
        DireccionDTO direccion = new DireccionDTO(1, 1,"Mar amarillo", "Prados del Tepeyac", 123, 54678);
        gestorPedido.seleccionarDireccion(direccion);
        
        pedido = gestorPedido.confirmarPedido(cotizacion);
        
        assertNotNull(pedido);
        assertEquals("CONFIRMADO", pedido.getEstado());
        assertEquals(1, pedido.getDetalles().size());
        assertEquals(direccion.getIdDireccion(), pedido.getDireccion().getIdDireccion());
    }
    @Test
    public void pedidoAlmacenadoConservaAlClienteTest() {
        DireccionDTO direccion = new DireccionDTO(1, 1,"Mar amarillo", "Prados del Tepeyac", 123, 54678);
        gestorPedido.seleccionarDireccion(direccion);
        
        pedido = gestorPedido.confirmarPedido(cotizacion);

        assertNotNull(pedido.getCliente());
        assertEquals(propuestaActual.getCliente().getId(), pedido.getCliente().getId());
    }
    
    @Test
    public void pedidoAlmacenadoCantidadMayorAExistenciaTest() {
        int cantidadAntes = new GestionInventarioFachada().consultarMaterial("Block de construccion").getCantidadDisponible();
        
        propuestaActual.getDetalles().get(0).setCantidad(cantidadAntes + 1);
        DireccionDTO direccion = new DireccionDTO(1, 1,"Mar amarillo", "Prados del Tepeyac", 123, 54678);
        gestorPedido.seleccionarDireccion(direccion);

        assertThrows(CreacionPedidoException.class, ()-> {
            gestorPedido.confirmarPedido(gestor.generarCotizacion(propuestaActual, "DOMICILIO"));
        });
        
        assertEquals(cantidadAntes, new GestionInventarioFachada().consultarMaterial("Block de construccion").getCantidadDisponible());
    }
}
