/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 *
 * @author Dell
 */
public class exprecionesregulares {
    public static void main(String[] args) {

        //  Borrar todas las veces que sale "la"
        System.out.println("--- 1. Borrar palabra repetida ---");
        String texto1 = "la casa y la puerta";
        Pattern regla1 = Pattern.compile("la");
        Matcher buscador1 = regla1.matcher(texto1);
        System.out.println(buscador1.replaceAll(""));
    //Encontrar cada vez que aparece
         System.out.println("\n--- 2. Buscar cada aparicion ---");
        String texto2 = "Java 10 y Java 21";
        Pattern regla2 = Pattern.compile("Java");
        Matcher buscador2 = regla2.matcher(texto2);
        while (buscador2.find()) {
            System.out.println("Hallado: " + buscador2.group());
       }
         
        //Sacar solo numeros
        System.out.println("\n--- 3. Solo numeros ---");
        String texto3 = "Factura 45 por 120 dolares";
        Pattern regla3 = Pattern.compile("[0-9]+");
        Matcher buscador3 = regla3.matcher(texto3);
        while (buscador3.find()) {
            System.out.println(buscador3.group());
        }

    }
}