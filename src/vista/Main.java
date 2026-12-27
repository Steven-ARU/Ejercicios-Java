package vista;

import controlador.CajeroControlador;
import modelo.SaldoInsuficienteException;

public class Main {

    public static void main(String[] args) {
        CajeroControlador controlador = new CajeroControlador();
        try {
            System.out.println(controlador.retirar(100, 40));
            System.out.println(controlador.retirar(100, 150));
        } catch (SaldoInsuficienteException e) {
            System.out.println(e.getMessage());
        }
    }
}
