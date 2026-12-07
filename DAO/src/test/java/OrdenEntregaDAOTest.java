
import Entidades.Camion;
import Entidades.Camionero;
import Entidades.Cliente;
import Entidades.DetallePedido;
import Entidades.Direccion;
import Entidades.Material;
import Entidades.OrdenEntrega;
import Entidades.Pedido;
import daos.OrdenEntregaDAO;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertEquals;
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
        List<Camion> camiones = new ArrayList<>();
        camiones.add(new Camion(1, 3000f));
        List<Camionero> camioneros = new ArrayList<>();
        camioneros.add(new Camionero(1, "Jose", "Perez", "Lopez"));
        Date fechaEntrega = new Date();
        
        OrdenEntrega orden = new OrdenEntrega(1, pedido, camiones, camioneros, new Date(), fechaEntrega, LocalTime.of(10, 30), LocalTime.of(12, 0),
        direccion, "CONFIRMADA");
        ordenes.add(orden);
        List<OrdenEntrega> resultado = dao.filtrarOrdenesHorario(ordenes, orden.getFecha(), LocalTime.of(10, 0), LocalTime.of(12, 0));
        
        assertEquals(1, resultado.size());
    }
}
