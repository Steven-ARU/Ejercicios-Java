package vista;

import controlador.BibliotecaControlador;
import java.util.List;
import java.util.Scanner;

/** La vista: solo pregunta datos y muestra resultados. No tiene reglas del negocio. */
public class Main {

    // static = pertenece a la clase y se comparte (main es static y solo puede usar lo static)
    // Scanner lee lo que el usuario escribe en la consola
    private static Scanner teclado = new Scanner(System.in);
    private static BibliotecaControlador controlador = new BibliotecaControlador();

    public static void main(String[] args) {
        int opcion;
        do { // do-while: muestra el menú al menos una vez y repite hasta elegir 0
            mostrarMenu();
            opcion = leerEntero("Elige una opción: ");
            switch (opcion) { // elige qué hacer según el número (case 1 -> ... significa "si es 1, haz esto")
                case 1 -> inscribirSocio();
                case 2 -> agregarLibro();
                case 3 -> mostrarLista(controlador.listarLibros(), "No hay libros todavía.");
                case 4 -> pedirPrestamo();
                case 5 -> renovarPrestamo();
                case 6 -> verPrestamos();
                case 0 -> System.out.println("Hasta luego.");
                default -> System.out.println("Opción no válida.");
            }
        } while (opcion != 0);
    }

    private static void mostrarMenu() {
        System.out.println("\n=== " + controlador.getNombreBiblioteca() + " ===");
        System.out.println("1. Inscribir socio");
        System.out.println("2. Agregar libro");
        System.out.println("3. Ver libros");
        System.out.println("4. Pedir préstamo");
        System.out.println("5. Renovar préstamo");
        System.out.println("6. Ver préstamos de un socio");
        System.out.println("0. Salir");
    }

    private static void inscribirSocio() {
        String nombre = leerTexto("Nombre: ");
        String codigo = leerTexto("Código: ");
        if (controlador.inscribirSocio(nombre, codigo)) {
            System.out.println("Socio inscrito.");
        } else {
            System.out.println("Ya existe un socio con ese código.");
        }
    }

    private static void agregarLibro() {
        String titulo = leerTexto("Título: ");
        int cantidad = leerEntero("Cantidad de ejemplares: ");
        controlador.agregarLibro(titulo, Math.max(cantidad, 1));
        System.out.println("Libro agregado.");
    }

    private static void pedirPrestamo() {
        mostrarLista(controlador.listarLibros(), "No hay libros todavía.");
        String codigo = leerTexto("Código del socio: ");
        int libro = leerEntero("Número del libro: ");
        System.out.println(controlador.prestar(codigo, libro));
    }

    private static void renovarPrestamo() {
        String codigo = leerTexto("Código del socio: ");
        int numero = leerEntero("Número del préstamo: ");
        System.out.println(controlador.renovar(codigo, numero));
    }

    private static void verPrestamos() {
        String codigo = leerTexto("Código del socio: ");
        List<String> prestamos = controlador.prestamosDe(codigo);
        if (prestamos == null) {
            System.out.println("No existe un socio con ese código.");
        } else {
            mostrarLista(prestamos, "Ese socio no tiene préstamos.");
        }
    }

    private static void mostrarLista(List<String> lineas, String mensajeVacio) {
        if (lineas.isEmpty()) {
            System.out.println(mensajeVacio);
        }
        lineas.forEach(System.out::println); // imprime cada texto de la lista
    }

    private static String leerTexto(String mensaje) {
        System.out.print(mensaje);
        return teclado.nextLine().trim(); // trim quita espacios sobrantes
    }

    private static int leerEntero(String mensaje) {
        while (true) { // repite hasta que escriba un número válido
            try {
                return Integer.parseInt(leerTexto(mensaje));
            } catch (NumberFormatException e) { // salta si el texto no es un número
                System.out.println("Escribe un número.");
            }
        }
    }
}
