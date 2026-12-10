/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package almacen;

import Entidades.AsignacionTransporte;
import Entidades.Camion;
import Entidades.Camionero;
import Entidades.Cliente;
import Entidades.DetallePaquete;
import Entidades.DetallePedido;
import Entidades.DetallePropuesta;
import Entidades.Direccion;
import Entidades.Material;
import Entidades.OrdenEntrega;
import Entidades.Paquete;
import Entidades.Pedido;
import Entidades.PropuestaMateriales;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 *
 * @author cinca
 */
public class Almacen {
    
    private static List<Cliente> clientes = new ArrayList<>();
    private static List<Direccion> direcciones = new ArrayList<>();
    private static List<Pedido> pedidos = new ArrayList<>();
    private static List<Material> materiales = new ArrayList<>();
    private static List<Camionero> camioneros = new ArrayList<>();
    private static List<OrdenEntrega> ordenesEntrega = new ArrayList<>();
    private static List<Camion> camiones = new ArrayList<>();


    //private static List<SolicitudReposicionDTO> solicitudesReposicion = new ArrayList<>();
    private static int siguienteIdSolicitudReposicion = 1;
    
    private static int siguienteIdPropuesta = 1;

    static {
        clientes.add(new Cliente(1, "Michelle", "Castillo", "Vizcarra", "1234567890"));
        direcciones.add(new Direccion(1, 1, "Mar amarillo", "Prados del Tepeyac", 123, 54678));
        materiales.add(new Material(1, "Block de construccion", "cualquiera", 12f, "pieza", 500, "Block", 12f));
        materiales.add(new Material(2, "Varilla metalica corrugada 3/8", "cualquiera", 20f, "m", 300, "Varilla", 0.56f));
        materiales.add(new Material(3, "Bulto de cemento 25kg", "Cemex", 50f, "bulto", 9, "Cemento", 25f));
        materiales.add(new Material(4, "Bulto de cemento 25kg", "PANAM", 48f, "bulto", 40, "Cemento", 25f));
        camioneros.add(new Camionero(1, "Mario", "Gallegos", "Martinez"));
        camioneros.add(new Camionero(2, "Jose", "Cueva", "Camacho"));
        camioneros.add(new Camionero(3, "Eric", "Gastelum", "Osuna"));   
        camiones.add(new Camion(1, 3000f));
        camiones.add(new Camion(2, 1500f));
        camiones.add(new Camion(3, 800f));
        
        Date hoy = new Date();
        Date manana = Date.from(LocalDate.now().plusDays(1).atStartOfDay(ZoneId.systemDefault()).toInstant());
        
        List<DetallePedido> detallesConfirmado = new ArrayList<>();         
        detallesConfirmado.add(new DetallePedido(materiales.get(0), 100, 12f, 1200f)); 
        pedidos.add(new Pedido(2, "DOMICILIO", hoy, "CONFIRMADO", 1200f, clientes.get(0), detallesConfirmado, direcciones.get(0)));
        
        List<DetallePedido> detallesProgramado = new ArrayList<>();
        detallesProgramado.add(new DetallePedido(materiales.get(1), 50, 20f, 1000f));
        Pedido pedidoProgramado = new Pedido(1, "DOMICILIO", hoy, "PROGRAMADO", 1000f, clientes.get(0), detallesProgramado, direcciones.get(0));
        pedidos.add(pedidoProgramado);
        
        List<AsignacionTransporte> asignaciones = new ArrayList<>();
        asignaciones.add(new AsignacionTransporte(camiones.get(1), camioneros.get(1)));

        ordenesEntrega.add(new OrdenEntrega(1, pedidoProgramado, asignaciones, hoy, manana,
        LocalTime.of(8, 0), LocalTime.of(12, 0), direcciones.get(0), "PROGRAMADA"));
        
        List<DetallePedido> detallesProgramadoCompleto = new ArrayList<>();
        detallesProgramadoCompleto.add(new DetallePedido(materiales.get(3), 40, 48f, 1920f));
        Pedido pedidoProgramadoCompleto = new Pedido(3, "DOMICILIO", hoy, "PROGRAMADO", 1920f, clientes.get(0), detallesProgramadoCompleto, direcciones.get(0));
        pedidos.add(pedidoProgramadoCompleto);

        List<AsignacionTransporte> asignacionesCompletas = new ArrayList<>();
        asignacionesCompletas.add(new AsignacionTransporte(camiones.get(0), camioneros.get(0)));
        asignacionesCompletas.add(new AsignacionTransporte(camiones.get(1), camioneros.get(1)));
        asignacionesCompletas.add(new AsignacionTransporte(camiones.get(2), camioneros.get(2)));

        ordenesEntrega.add(new OrdenEntrega(2, pedidoProgramadoCompleto, asignacionesCompletas, hoy, manana,
        LocalTime.of(12, 0), LocalTime.of(16, 0), direcciones.get(0), "PROGRAMADA"));
    }
    
    public static Cliente obtenerCliente() {
        if (clientes.isEmpty()) {
            return null;
        }

        return clientes.get(0);
    }

    public static Cliente GuardarCliente(Cliente cliente) {
        if (cliente == null) {
            return null;
        }

        if (cliente.getIdCliente() <= 0) {
            int siguienteId = 1;

            for (int i = 0; i < clientes.size(); i++) {
                if (clientes.get(i).getIdCliente() >= siguienteId) {
                    siguienteId = clientes.get(i).getIdCliente() + 1;
                }
            }

            cliente.setIdCliente(siguienteId);
        }
        
        clientes.add(cliente);
        return cliente;
    }

    public static List<Cliente> obtenerClientes() {
        return clientes;
    }

    public static Cliente buscarCliente(String telefono) {
        if (telefono == null) {
            return null;
        }

        for (int i = 0; i < clientes.size(); i++) {
            if (clientes.get(i).getTelefono().equals(telefono.trim())) {
                return clientes.get(i);
            }
        }

        return null;
    }
    
    
    public static List<Material> obtenerMateriales() {
        return new ArrayList<>(materiales);
    }

    public static Material buscarMaterial(String nombre){
        if(nombre == null) {
           return null;
        }
        for(Material material: obtenerMateriales()){
            if(material.getNombre() != null && material.getNombre().toLowerCase().contains(nombre.toLowerCase())){
                return material;
            }
        }
        return null;
    }
        
    
    public static Material buscarMaterialPorId(int id){
        if(id < 0) {
           return null;
        }
        for(Material material: obtenerMateriales()){
            if(material.getIdMaterial() == id){
                return material;
            }
        }
        return null;
    }

    public static List<Paquete> obtenerPaquetes() {
        List<DetallePaquete> detallespaquete = new ArrayList<>();
        // o sea que la barda usa 50 blocks de construccion y 10 bultos de cemento
        detallespaquete.add(new DetallePaquete(obtenerMateriales().get(0), 50));
        detallespaquete.add(new DetallePaquete(obtenerMateriales().get(2), 10));
        
        List<Paquete> paquetes = new ArrayList<>();
        paquetes.add(new Paquete(1, "Barda de block 10m", 10, "m", "Barda", detallespaquete));
        return paquetes;
    }
    
    public static PropuestaMateriales obtenerPropuestaMock() {
        
        List<DetallePropuesta> detallesPropuesta = new ArrayList<>();
        
        detallesPropuesta.add(new DetallePropuesta(obtenerMateriales().get(0), 50, 12f));
        detallesPropuesta.add(new DetallePropuesta(obtenerMateriales().get(2), 10, 50f));
        return new PropuestaMateriales(1100f, 60, detallesPropuesta);
    }
    
    public static List<Direccion> obtenerDirecciones(int idCliente) {
        List<Direccion> direccionesCliente = new ArrayList<>();
        
        for(int i = 0; i< direcciones.size(); i++) {
            Direccion direccion = direcciones.get(i);           
            if(direccion.getIdCliente() == idCliente) {
                direccionesCliente.add(direccion);
            }
        }

        return direccionesCliente;
     }
    
    
    public static Direccion guardarDireccion(int idCliente, Direccion direccion) {
        if (idCliente<= 0 || direccion == null) {
            return null;
        }
        direccion.setIdCliente(idCliente);
        direcciones.add(direccion);
        return direccion;
    }
    
    
    public static Pedido guardarPedido(Pedido pedido) {
        if(pedido == null) {           
           return null;
        }
        
        int id = 1;
        for(int i = 0; i<pedidos.size(); i++) {
            if(pedidos.get(i).getIdPedido() >= id) {
                id = pedidos.get(i).getIdPedido() + 1;
            }
        }
        pedido.setIdPedido(id);
        pedidos.add(pedido);
        return pedido;
    }
    
    public static List<Pedido> obtenerPedidosConfirmados() {
        List<Pedido> confirmados = new ArrayList<>();
        
        for(int i = 0; i<pedidos.size(); i++) {
            if("CONFIRMADO".equals(pedidos.get(i).getEstado())) {
                confirmados.add(pedidos.get(i));
            }
        }
        return confirmados;
    }
    
    public static Pedido consultarPedidoPorId(int idPedido) {
        if(idPedido < 0) {
           return null;
        }
        for(int i = 0; i < pedidos.size(); i++){
            if(pedidos.get(i).getIdPedido() == idPedido){
                return pedidos.get(i);
            }
        }
        return null;       
    }
    public static List<Pedido> consultarPedidoPorTelefono(String telefono) {
        List<Pedido> consultados = new ArrayList<>();
        for(int i = 0; i < pedidos.size(); i++){
            if(pedidos.get(i).getCliente() != null && pedidos.get(i).getCliente().getTelefono().equals(telefono)){
                consultados.add(pedidos.get(i));
            }
        }
        return consultados;       
    }
    
    public static List<Camionero> obtenerCamioneros() {
        return new ArrayList<>(camioneros);
    }
    
    public static Camionero consultarCamioneroPorId(int idCamionero) {
        if(idCamionero < 0) {
           return null;
        }
        for(int i = 0; i < camioneros.size(); i++){
            if(camioneros.get(i).getIdCamionero() == idCamionero){
                return camioneros.get(i);
            }
        }
        return null;       
    }   
    
    public static OrdenEntrega guardarOrdenEntrega(OrdenEntrega ordenEntrega) {
        if(ordenEntrega == null) {           
           return null;
        }
        
        int id = 1;
        for(int i = 0; i < ordenesEntrega.size(); i++) {
            if(ordenesEntrega.get(i).getIdOrdenEntrega() >= id) {
                id = ordenesEntrega.get(i).getIdOrdenEntrega() + 1;
            }
        }
        ordenEntrega.setIdOrdenEntrega(id);
        ordenesEntrega.add(ordenEntrega);
        return ordenEntrega;
    }
    
    public static List<OrdenEntrega> obtenerOrdenesEntrega() {
        return new ArrayList<>(ordenesEntrega);
    }
    
    public static List<Camion> obtenerCamiones() {
        return new ArrayList<>(camiones);
    }
    
    public static Camion consultarCamionPorId(int idCamion) {
        if(idCamion < 0) {
           return null;
        }
        for(int i = 0; i < camiones.size(); i++){
            if(camiones.get(i).getIdCamion()== idCamion){
                return camiones.get(i);
            }
        }
        return null;       
    }   
    
    public static float consultarCapacidad(int idCamion) {
        for(int i = 0; i < camiones.size(); i++){
            if(camiones.get(i).getIdCamion() == idCamion){
                return camiones.get(i).getCapacidad();
            }
        }
        return 0;       
    }    
    
    public static float consultarPesoPorMaterial(int idMaterial) {
        for(int i = 0; i < materiales.size(); i++){
            if(materiales.get(i).getIdMaterial() == idMaterial){
                return materiales.get(i).getPesoUnidad();
            }
        }
        return 0;          
    }
    
    
}
    
   // public static boolean guardarSolicitudReposicion(SolicitudReposicionDTO solicitud) {
      //  if (solicitud == null) {
      //      return false;
       // }

       //solicitud.setIdSolicitud(siguienteIdSolicitudReposicion++);
       // solicitud.setFechaSolicitud(new Date());
       // solicitud.setEstado("PENDIENTE");
        //return solicitudesReposicion.add(solicitud);
    //}

    //public static List<SolicitudReposicionDTO> obtenerSolicitudesReposicion() {
        //return new ArrayList<>(solicitudesReposicion);
    //}

