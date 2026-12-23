package vista;

import controlador.PedidoControlador;

/** La vista: solo muestra resultados. */
public class Main {

    public static void main(String[] args) {
        PedidoControlador controlador = new PedidoControlador();
        System.out.println("Con IVA 15 %: " + controlador.totalEcuador(100));
        System.out.println("Con IVA 8 %: " + controlador.totalConIva(100, 8));
    }
}
