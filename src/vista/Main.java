package vista;

import controlador.TurnoControlador;

/** La vista: solo muestra resultados. */
public class Main {

    public static void main(String[] args) {
        TurnoControlador controlador = new TurnoControlador();
        System.out.println("Turnos al iniciar: " + controlador.total());
        System.out.println(controlador.emitir("Ana"));
        System.out.println(controlador.emitir("Luis"));
        System.out.println(controlador.emitir("Marta"));
        System.out.println("Turnos emitidos: " + controlador.total());
    }
}
