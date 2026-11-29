/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package adapters;

import Entidades.Cliente;
import dtos.ClienteDTO;

/**
 *
 * @author cinca
 */
public class ClienteAdaptador {
    
    public static Cliente covertirAEntidad(ClienteDTO clienteDTO) {
        if (clienteDTO == null) {
            return null;
        }
        
        return new Cliente(
                clienteDTO.getId(),
                clienteDTO.getNombre(),
                clienteDTO.getApellidoPa(),
                clienteDTO.getApellidoMa(),
                clienteDTO.getTelefono()
        );
    }
    
        public static ClienteDTO covertirADTO(Cliente cliente) {
        if (cliente == null) {
            return null;
        }
        
        return new ClienteDTO(
                cliente.getIdCliente(),
                cliente.getNombres(),
                cliente.getApellidoPaterno(),
                cliente.getApellidoMaterno(),
                cliente.getTelefono()
        );
    }
    
}
