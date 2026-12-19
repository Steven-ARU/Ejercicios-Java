/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vista;

import modelo.dependencia.Documento;
import modelo.dependencia.Impresora;

/**
 *
 * @author ASUS
 */
public class MainDependencia {
    public static void main(String[] args) {
        Impresora imp = new Impresora("Epson");
        Documento doc1 = new Documento("Informe_UML.pdf");
        Documento doc2 = new Documento("Facutra_1001.pdf");
        
        
        imp.imprimir(doc1);
        imp.imprimir(doc2);
        
    }
    
}
