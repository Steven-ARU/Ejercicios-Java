/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vista;

import modelo.asociacion.Cliente;
import modelo.asociacion.Pedido;

/**
 *
 * @author ASUS
 */
public class MainAsociacion {
    public static void main(String[] args) {
        //Aqui estamos instanciando un cliente
        Cliente c1 = new Cliente("Maria Torres");
        
        //Instanciar Pedido
        
        Pedido p1 = new Pedido(101, c1);
        
        p1.mostrarPedido();
        
    }
    
}
