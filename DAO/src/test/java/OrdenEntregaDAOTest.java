
import Entidades.AsignacionTransporte;
import Entidades.Camion;
import Entidades.Camionero;
import Entidades.Cliente;
import Entidades.DetallePedido;
import Entidades.Direccion;
import Entidades.Material;
import Entidades.OrdenEntrega;
import Entidades.Pedido;
import daos.CamionDAO;
import daos.OrdenEntregaDAO;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author cinca
 */
public class OrdenEntregaDAOTest {
    @Test
    public void filtrarOrdenesEnHorarioTest() {
        OrdenEntregaDAO dao = OrdenEntregaDAO.getInstance();        
        List<OrdenEntrega> ordenes = new ArrayList<>();
        Date fecha = new GregorianCalendar(2026, Calendar.DECEMBER, 10).getTime();

        Direccion direccion = new Direccion(1, 1, "Mar amarillo", "Prados del Tepeyac", 123, 54678);
        Cliente cliente = new Cliente(1, "Michelle", "Castillo", "Vizcarra", "1234567890");
        Material mat = new Material(1, "si", "si", 3f, "m", 3, "tipo", 34f);
        List<DetallePedido> detalles = new ArrayList<>();
        detalles.add(new DetallePedido(mat, 1, 3f, 103f));
        Pedido pedido = new Pedido(1, "DOMICILIO", fecha, "CONFIRMADO", 100f, cliente, detalles, direccion);
        Camion camion =  new Camion(1, 3000f);      
        Camionero camionero = new Camionero(1, "Jose", "Perez", "Lopez");
        
        Date fechaEntrega = new Date();
        
        List<AsignacionTransporte> asignaciones = new ArrayList<>();
        asignaciones.add(new AsignacionTransporte(camion, camionero));
        
        OrdenEntrega orden = new OrdenEntrega(2, pedido, asignaciones, new Date(), fechaEntrega, LocalTime.of(10, 30), LocalTime.of(12, 0),
        direccion, "PROGRAMADA");
        ordenes.add(orden);
        List<OrdenEntrega> resultado = dao.filtrarOrdenesHorario(ordenes, orden.getFechaEntrega(), LocalTime.of(10, 0), LocalTime.of(12, 0));
        
        assertEquals(1, resultado.size());
    }
    
    @Test
    public void camionOcupadoNoApareceLibre() {
        Date manana = Date.from(LocalDate.now().plusDays(1)
                      .atStartOfDay(ZoneId.systemDefault()).toInstant());
        List<Camion> libres = CamionDAO.getInstance()
                      .obtenerCamionesLibres(manana, LocalTime.of(9, 0), LocalTime.of(10, 0));
        
        assertFalse(contieneCamion(libres, 2));
    }
    
    private boolean contieneCamion(List<Camion> camiones, int idCamion) {
        for(int i = 0; i<camiones.size(); i++) {
            if(camiones.get(i).getIdCamion()== idCamion) {
                return true;
            }
        }
        return false;
    }
    
    @Test
    public void camionNoTieneEmpalmeApareceLibre() {
       Date manana = Date.from(LocalDate.now().plusDays(1).atStartOfDay(ZoneId.systemDefault()).toInstant());
        List<Camion> camionesLibres = CamionDAO.getInstance().obtenerCamionesLibres(manana, LocalTime.of(16,0), LocalTime.of(17,0));
        assertTrue(contieneCamion(camionesLibres, 2));
    }
}
