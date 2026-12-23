package controlador;

import modelo.Conversor;

/** El controlador: une la vista con el modelo. */
public class ConversorControlador {

    public double aFahrenheit(double celsius) {
        return Conversor.convertir(celsius);   // usa la versión con double
    }

    public double aKilometros(int metros) {
        return Conversor.convertir(metros);    // usa la versión con int
    }
}
