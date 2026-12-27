package modelo;

public class Cajero {

    public double retirar(double saldo, double monto) throws SaldoInsuficienteException {
        if (monto > saldo) {
            throw new SaldoInsuficienteException("Saldo insuficiente. Disponible: $" + saldo);
        }
        return saldo - monto;
    }
}
