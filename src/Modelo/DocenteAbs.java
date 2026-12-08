/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author R0DR1X
 */
public class DocenteAbs extends PersonaPrivate implements CalcularSueldo {
    private String carreraenseña;
    private int numeroHijos;
    private boolean cuartoNivel;
    private String mesActual;

    public DocenteAbs() {
    }

    public DocenteAbs(String carreraenseña, int numeroHijos, boolean cuartoNivel, String mesActual) {
        this.carreraenseña = carreraenseña;
        this.numeroHijos = numeroHijos;
        this.cuartoNivel = cuartoNivel;
        this.mesActual = mesActual;
    }

    public DocenteAbs(String carreraenseña, int numeroHijos, boolean cuartoNivel, String mesActual, int idPersona, String nombres, String apellidos, String cedula, String direccion, String telefono, String correoElectronico, String fechaNacimiento, String genero) {
        super(idPersona, nombres, apellidos, cedula, direccion, telefono, correoElectronico, fechaNacimiento, genero);
        this.carreraenseña = carreraenseña;
        this.numeroHijos = numeroHijos;
        this.cuartoNivel = cuartoNivel;
        this.mesActual = mesActual;
    }

    public String getCarreraenseña() {
        return carreraenseña;
    }

    public void setCarreraenseña(String carreraenseña) {
        this.carreraenseña = carreraenseña;
    }

    public int getNumeroHijos() {
        return numeroHijos;
    }

    public void setNumeroHijos(int numeroHijos) {
        this.numeroHijos = numeroHijos;
    }

    public boolean isCuartoNivel() {
        return cuartoNivel;
    }

    public void setCuartoNivel(boolean cuartoNivel) {
        this.cuartoNivel = cuartoNivel;
    }

    public String getMesActual() {
        return mesActual;
    }

    public void setMesActual(String mesActual) {
        this.mesActual = mesActual;
    }

    @Override
    public double calcularSueldo() {
        return 0.00;
    }
    
    
    

    }
