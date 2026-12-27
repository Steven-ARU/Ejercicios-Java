package controlador;

import modelo.Division;

public class DivisionControlador {

    private Division modelo = new Division();

    public String dividir(int dividendo, int divisor) {
        try {
            return "Resultado: " + modelo.dividir(dividendo, divisor);
        } catch (ArithmeticException e) {
            return "Error: no se puede dividir para cero.";
        }
    }
}
