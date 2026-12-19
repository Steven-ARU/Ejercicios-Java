/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo.dependencia;

/**
 *
 * @author ASUS
 */
public class Impresora {
    private String marca;

    public Impresora(String marca) {
        this.marca = marca;
    }
    
    //Recibiendo un documento solo como parametro del metodo (uso temporal)
    
    public void imprimir(Documento doc) {
        System.out.println("Impresora " + this.marca + " imprimiendo: " + doc.getTitulo());
    }
    
}
