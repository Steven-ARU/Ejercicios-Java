package vista;

import controlador.ConversorControlador;

/** La vista: solo muestra resultados. */
public class Main {

    public static void main(String[] args) {
        ConversorControlador controlador = new ConversorControlador();
        System.out.println("25.0 C = " + controlador.aFahrenheit(25.0) + " F");
        System.out.println("1500 m = " + controlador.aKilometros(1500) + " km");
    }
}
