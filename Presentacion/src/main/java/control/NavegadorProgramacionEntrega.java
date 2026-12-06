/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package control;

import pantallasProgramarEntrega.BC_EntregaConfirmada;
import pantallasProgramarEntrega.BC_PedidosConfirmados;
import pantallasProgramarEntrega.BC_ProgramacionEntrega;

/**
 *
 * @author cinca
 */
public class NavegadorProgramacionEntrega {
    private Navegador navegadorPrincipal; 
    
    BC_PedidosConfirmados pedidosConfirmados;
    BC_EntregaConfirmada entregaConfirmada;
    BC_ProgramacionEntrega programacionEntrega;
    
    public NavegadorProgramacionEntrega(Navegador navegadorPrincipal) {
        this.navegadorPrincipal = navegadorPrincipal;
    }
    
    public void mostrarListaPedidosConfirmados() {
        if(pedidosConfirmados == null) {
           pedidosConfirmados = new BC_PedidosConfirmados(this);
        }
        navegadorPrincipal.cambiarPanel(pedidosConfirmados);    
    }
    
    public void mostrarProgramacionEntrega() {
        if(programacionEntrega == null) {
           programacionEntrega = new BC_ProgramacionEntrega(this);
        }
        navegadorPrincipal.cambiarPanel(programacionEntrega);    
    }        
    
    public void mostrarEntregaProgramada() {
        entregaConfirmada = new BC_EntregaConfirmada(navegadorPrincipal.framePrincipal, this);
               
        entregaConfirmada.setVisible(true);    
    }         
    
    public void mostrarMenuPrincipal() {
        navegadorPrincipal.mostrarPanelMenuPrincipal();
    }

}
