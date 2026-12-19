/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo.herencia;

/**
 *
 * @author ASUS
 */
public class Perro extends Animal{
    private String raza;
    private boolean esAdiestrado;

    public Perro() {
    }

    public Perro(String raza, boolean esAdiestrado, String nombre, int edad, double peso) {
        super(nombre, edad, peso);
        this.raza = raza;
        this.esAdiestrado = esAdiestrado;
    }

    public String getRaza() {
        return raza;
    }

    public void setRaza(String raza) {
        this.raza = raza;
    }

    public boolean isEsAdiestrado() {
        return esAdiestrado;
    }

    public void setEsAdiestrado(boolean esAdiestrado) {
        this.esAdiestrado = esAdiestrado;
    }
    
    public void ladrar() {
        System.out.println(getNombre() + " " + this.raza + " ladra: ¡Guau, Guauuu, guauu!");        
    }

    @Override
    public double calcularDosisVacuna() {
        return getPeso() * 0.5;
    }
    
    
    
    
}
