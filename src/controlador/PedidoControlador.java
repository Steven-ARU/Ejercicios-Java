package controlador;

import modelo.Pedido;

/** El controlador: une la vista con el modelo. */
public class PedidoControlador {

    public double totalEcuador(double subtotal) {
        return Pedido.CalculadoraImpuestos.calcularTotal(subtotal);
    }

    public double totalConIva(double subtotal, double iva) {
        return Pedido.CalculadoraImpuestos.calcularTotal(subtotal, iva);
    }
}
