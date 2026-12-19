/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vista;

import modelo.agregacion.Computadora;
import modelo.agregacion.Periferico;

/**
 *
 * @author ASUS
 */
public class MainAgregacion {
    public static void main(String[] args) {
        // crear los objetos 
        
        Periferico mouse = new Periferico("Mouse óptico");
        
        Computadora pc = new Computadora("HP", mouse);
        
        pc.setPeriferico(null);
        pc.setPeriferico(mouse);
        pc.mostrarEquipo();
    }
    
}
