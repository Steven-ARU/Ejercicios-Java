package vista;

import modelo.Docente;
import modelo.Estudiante;
import modelo.Pagable;
import modelo.Persona;
import modelo.Validador;

public class Main {

    public static void main(String[] args) {

        // Persona p = new Persona(...);  // ERROR: una clase abstracta no se instancia
        // (en HerenciaIIPA2026 esto sí se podía hacer, porque ahí Persona
        // no era abstracta; era una clase normal)

        // POLIMORFISMO: una lista de Persona con objetos de clases hijas
        Persona[] lista = {
            new Estudiante("Steven", "Rodríguez", "1003297791", "steven@ist17dejulio.edu.ec",
                    "0991234567", "TSDS", 2, "TSDSN279126"),
            new Estudiante("Ana", "Pérez", "1003297792", "ana@correo",
                    "0991234567", "TSDS", 2, "TSDSN213226"),
            new Docente("Luis", "Mora", "1002003000", "lmora@ist17dejulio.edu.ec",
                    "0987654321", 12.5, 20)
        };

        System.out.println("===== PERSONAS (clase abstracta + interfaz Validable) =====");
        for (Persona p : lista) {
            p.imprimir();
            System.out.println("   Validación: " + p.resultado());

            // Solo los que implementan Pagable tienen calcularPago().
            // Esto es nuevo: en HerenciaIIPA2026 no había esta comprobación
            // porque no existía la interfaz Pagable. Aquí instanceof me
            // dice en tiempo de ejecución si ESTE objeto en particular
            // cumple ese segundo contrato (Estudiante no, Docente sí).
            if (p instanceof Pagable) {
                System.out.println("   Pago mensual: $" + ((Pagable) p).calcularPago());
            }
        }

        System.out.println("\n===== PRUEBAS DE EXPRESIONES REGULARES =====");
        probarCorreo("juan@gmail.com");
        probarCorreo("juan@gmail");
        probarCorreo("juan.gmail.com");
        probarTelefono("0991234567");
        probarTelefono("0891234567");
        probarMatricula("TSDSN279126", 2, "1003297791");
        probarMatricula("tiotv113226", 1, "1002003132");
        probarMatricula("ABCDN279126", 2, "1003297791");
    }

    private static void probarCorreo(String c) {
        System.out.println("Correo " + c + " -> " + Validador.correoValido(c));
    }

    private static void probarTelefono(String t) {
        System.out.println("Teléfono " + t + " -> " + Validador.telefonoValido(t));
    }

    private static void probarMatricula(String m, int nivel, String ced) {
        System.out.println("Matrícula " + m + " (nivel " + nivel + ", cédula " + ced
                + ") -> " + Validador.matriculaValida(m, nivel, ced));
    }
}
