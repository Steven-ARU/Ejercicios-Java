package modelo;

public class Pedido {

    public static class CalculadoraImpuestos {   // clase estática anidada

        // Devuelve el subtotal más el IVA indicado (ejemplo: 15)
        public static double calcularTotal(double subtotal, double porcentajeIva) {
            return subtotal + subtotal * porcentajeIva / 100;
        }

        // Si no se indica el IVA, se usa 15 % (Ecuador)
        public static double calcularTotal(double subtotal) {
            return calcularTotal(subtotal, 15);
        }
    }
}
