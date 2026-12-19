/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vista;

import modelo.herencia.Gallina;
import modelo.herencia.Gato;
import modelo.herencia.Perro;

/**
 *
 * @author ASUS
 */
public class MainHerencia {
    public static void main(String[] args) {
        Perro p = new Perro("Labrador", true, "Firulais", 3, 12.0);
        Gato g = new Gato("Blanco", true, "Michu", 2, 4.0);
        Gallina ga = new Gallina(6, true, "Clotilde", 1, 2.0);
        
        
        p.ladrar();
        System.out.println("Dosis vacuna perro: " + p.calcularDosisVacuna() + " ml\n");
        
        g.maullar();
        System.out.println ("Dosis vacuna gato: " + g.calcularDosisVacuna() + " ml\n");
        
        ga.cacarear();
        System.out.println("Dosis vacuna Gallina: " + ga.calcularDosisVacuna() + " ml\n");




    }
    
    
}
