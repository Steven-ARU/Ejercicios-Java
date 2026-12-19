/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo.agregacion;

/**
 *
 * @author ASUS
 */
public class Computadora {
    private String marca;
    private Periferico periferico; 

    public Computadora() {
    }

    public Computadora(String marca, Periferico periferico) {
        this.marca = marca;
        this.periferico = periferico;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public Periferico getPeriferico() {
        return periferico;
    }

    public void setPeriferico(Periferico periferico) {
        this.periferico = periferico;
    }
    
    
    public void mostrarEquipo() {
        System.out.println("Computadora " + this.marca + " tiene conectado: " + periferico.getTipo());
    }
    
    
    
}
