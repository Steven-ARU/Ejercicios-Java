/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo.herencia;

/**
 *
 * @author ASUS
 */
public class Gato extends Animal {
    private String colorPelaje;
    private boolean usaArenero;

    public Gato() {
    }

    public Gato(String colorPelaje, boolean usaArenero, String nombre, int edad, double peso) {
        super(nombre, edad, peso);
        this.colorPelaje = colorPelaje;
        this.usaArenero = usaArenero;
    }

    public String getColorPelaje() {
        return colorPelaje;
    }

    public void setColorPelaje(String colorPelaje) {
        this.colorPelaje = colorPelaje;
    }

    public boolean isUsaArenero() {
        return usaArenero;
    }

    public void setUsaArenero(boolean usaArenero) {
        this.usaArenero = usaArenero;
    }
    
    public void maullar() {
        System.out.println(getNombre() + "pelaje" + this.colorPelaje + " maulla: ¡miauu!");
    }

    @Override
    public double calcularDosisVacuna() {
        return getPeso() * 0.3;
    }
    
    
    
}
