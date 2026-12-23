package vista;

import controlador.ContadorControlador;

/** La vista: solo muestra resultados. */
public class Main {

    public static void main(String[] args) {
        ContadorControlador controlador = new ContadorControlador();
        System.out.println("Objetos: " + controlador.total());
        controlador.crearObjeto();
        controlador.crearObjeto();
        controlador.crearObjeto();
        System.out.println("Objetos: " + controlador.total());
    }
}
