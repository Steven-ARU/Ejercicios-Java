/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Vista;

import Modelo.DocenteAbs;

/**
 *
 * @author R0DR1X
 */
public class MainM {
    public static void main(String[] args) {
        DocenteAbs p1 = new DocenteAbs();
        p1.setCedulaPersona("1004495030");
        p1.setCarreraenseña("tsdS");
        p1.setNumeroHijos(2);
        System.out.println(p1.calcularSueldo());
    }
}
