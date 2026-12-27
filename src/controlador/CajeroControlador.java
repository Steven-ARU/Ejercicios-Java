package controlador;

import modelo.Cajero;
import modelo.SaldoInsuficienteException;

public class CajeroControlador {

    private Cajero modelo = new Cajero();

    public String retirar(double saldo, double monto) throws SaldoInsuficienteException {
        return "Retiro exitoso. Saldo restante: $" + modelo.retirar(saldo, monto);
    }
}
