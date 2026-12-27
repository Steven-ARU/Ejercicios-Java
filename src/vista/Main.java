package vista;

import controlador.ConversorControlador;

public class Main {

    public static void main(String[] args) {
        ConversorControlador controlador = new ConversorControlador();
        String[] pruebas = {"25", "abc", null};

        for (String texto : pruebas) {
            System.out.println(controlador.convertir(texto));
        }
    }
}
