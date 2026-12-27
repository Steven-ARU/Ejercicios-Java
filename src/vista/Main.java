package vista;

import controlador.FrutasControlador;

public class Main {

    public static void main(String[] args) {
        FrutasControlador controlador = new FrutasControlador();
        try {
            System.out.println(controlador.leer(5));
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Error: el índice no existe.");
        } finally {
            System.out.println("Operación de lectura finalizada");
        }
    }
}