/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo.herencia;

/**
 *
 * @author ASUS
 */
public class Gallina extends Animal {
    private int huevosPorSemana;
    private boolean esPonedora; 

    public Gallina() {
    }

    public Gallina(int huevosPorSemana, boolean esPonedora, String nombre, int edad, double peso) {
        super(nombre, edad, peso);
        this.huevosPorSemana = huevosPorSemana;
        this.esPonedora = esPonedora;
    }

    public int getHuevosPorSemana() {
        return huevosPorSemana;
    }

    public void setHuevosPorSemana(int huevosPorSemana) {
        this.huevosPorSemana = huevosPorSemana;
    }

    public boolean isEsPonedora() {
        return esPonedora;
    }


    public void setEsPonedora(boolean esPonedora) {
        this.esPonedora = esPonedora;
    }
    
    public void cacarear() { 
        System.out.println(getNombre() + "Cacarea: ¡kikirikii! | Huevos/semana: " + this.huevosPorSemana );
    }    

    @Override
    public double calcularDosisVacuna() {
        return getPeso() * 0.1;
    }
    
    
    
}
