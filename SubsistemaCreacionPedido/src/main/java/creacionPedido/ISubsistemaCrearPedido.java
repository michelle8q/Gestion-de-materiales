/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package creacionPedido;

import dtos.ClienteDTO;
import dtos.CotizacionDTO;
import dtos.DetallePropuestaDTO;
import dtos.DireccionDTO;
import dtos.MaterialDTO;
import dtos.PedidoDTO;
import dtos.PaqueteDTO;
import dtos.PropuestaMaterialesDTO;
import excepciones.CreacionPedidoException;
import java.util.List;

/**
 * Interfaz del subsistema para la creacion del pedido. Ofrece a  
 * la obtencion de la informacion que necesite cualquier modulo.
 * 
 * @author cinca
 */
public interface ISubsistemaCrearPedido { 


    void iniciarCarrito(PropuestaMaterialesDTO propuesta);

    void iniciarVenta(ClienteDTO cliente);
    
    boolean agregarAlCarrito(MaterialDTO material, int cantidad);
    
    void agregarAlCarrito(PaqueteDTO paqueteInstancia, float medidaSolicitada);

    boolean eliminarDelCarrito(DetallePropuestaDTO detalle);
    
    void limpiarPropuestaActual();

    void cancelarVenta();

    boolean sustituirMaterial(DetallePropuestaDTO detalle, MaterialDTO nuevo);

    List<DetallePropuestaDTO> getDetallesCarrito();

    int obtenerCantidadNecesaria(DetallePropuestaDTO detalle, MaterialDTO candidato);

    List<MaterialDTO> obtenerMaterialesSustitutos(DetallePropuestaDTO detalle);

    float obtenerSubtotal();

    boolean cambiarCantidad(DetallePropuestaDTO detalle, int cantidadCambiar, int cantidadOriginal);

    void establecerTipoEntrega(String tipo);

    String obtenerTipoEntrega();

    void seleccionarDireccion(DireccionDTO direccion);

    DireccionDTO obtenerDireccionSeleccionada();

    List<DireccionDTO> obtenerDirecciones(int idCliente);

    DireccionDTO guardarDireccion(int idCliente, DireccionDTO direccion);

    PedidoDTO confirmarPedido() throws CreacionPedidoException;

    CotizacionDTO generarCotizacion();
    
    CotizacionDTO obtenerCotizacionActual();

    ClienteDTO consultarCliente(String telefono) throws CreacionPedidoException;
    
    ClienteDTO registrarCliente(ClienteDTO cliente) throws CreacionPedidoException;

    ClienteDTO obtenerClienteActual();
}
