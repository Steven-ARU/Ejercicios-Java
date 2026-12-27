package controlador;

import modelo.Conversor;

public class ConversorControlador {

    private Conversor modelo = new Conversor();

    public String convertir(String texto) {
        try {
            return "Número: " + modelo.convertir(texto);
        } catch (NumberFormatException | NullPointerException e) {
            return "Error: \"" + texto + "\" no es un entero válido.";
        }
    }
}
