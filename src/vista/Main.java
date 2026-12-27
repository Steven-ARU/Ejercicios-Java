package vista;

import controlador.FrutasControlador;

public class Main {

    public static void main(String[] args) {
        FrutasControlador controlador = new FrutasControlador();
        System.out.println(controlador.leer(5));
    }
}
