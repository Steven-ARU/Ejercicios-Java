package controlador;

import java.util.ArrayList;
import java.util.List;
import modelo.Biblioteca;
import modelo.Bibliotecario;
import modelo.Ejemplar;
import modelo.Libro;
import modelo.Prestamo;
import modelo.Socio;

/** Recibe lo que pide la vista, usa el modelo y devuelve textos listos para mostrar.
 *  Aquí van las validaciones; la vista no decide nada. */
public class BibliotecaControlador {

    // Objetos del modelo que el controlador maneja
    private Biblioteca biblioteca = new Biblioteca("Biblioteca Central");
    private Bibliotecario bibliotecario = new Bibliotecario("Ana", "mañana");
    private List<Libro> catalogo = new ArrayList<>();

    public BibliotecaControlador() {
        cargarDatosDeEjemplo(); // al crear el controlador ya hay datos para probar el menú
    }

    // Datos de ejemplo: así se prueba sin escribir todo a mano. Se pueden borrar sin problema.
    private void cargarDatosDeEjemplo() {
        inscribirSocio("María López", "S-100");
        inscribirSocio("Carlos Ruiz", "S-101");
        agregarLibro("Cien años de soledad", 3);
        agregarLibro("Don Quijote de la Mancha", 2);
        agregarLibro("El principito", 1);
        // María ya tiene prestado El principito: ese libro queda sin ejemplares libres
        Socio maria = biblioteca.buscarSocio("S-100");
        maria.pedirPrestamo(catalogo.get(2).ejemplarLibre());
    }

    public String getNombreBiblioteca() {
        return biblioteca.getNombre();
    }

    public boolean inscribirSocio(String nombre, String codigo) {
        if (biblioteca.buscarSocio(codigo) != null) {
            return false; // false = no se pudo: ese código ya existe
        }
        biblioteca.inscribir(new Socio(nombre, codigo));
        return true;
    }

    public void agregarLibro(String titulo, int cantidadEjemplares) {
        Libro libro = new Libro(titulo); // ya nace con el ejemplar 1
        // el ciclo "for" repite: empieza en 2 y sube de a 1 hasta llegar a la cantidad
        for (int numero = 2; numero <= cantidadEjemplares; numero++) {
            libro.agregarEjemplar(numero);
        }
        catalogo.add(libro);
    }

    public List<String> listarLibros() {
        List<String> lineas = new ArrayList<>(); // lista de textos que se devolverán a la vista
        for (int i = 0; i < catalogo.size(); i++) {
            Libro libro = catalogo.get(i);
            int libres = 0;
            for (Ejemplar ejemplar : libro.getEjemplares()) {
                if (ejemplar.estaLibre()) {
                    libres++;
                }
            }
            lineas.add((i + 1) + ". " + libro.getTitulo() + " (" + libres + " de "
                    + libro.getEjemplares().size() + " ejemplares libres)");
        }
        return lineas;
    }

    public String prestar(String codigoSocio, int posicionLibro) {
        Socio socio = biblioteca.buscarSocio(codigoSocio);
        if (socio == null) {
            return "No existe un socio con ese código.";
        }
        if (posicionLibro < 1 || posicionLibro > catalogo.size()) {
            return "Ese libro no existe.";
        }
        Libro libro = catalogo.get(posicionLibro - 1); // la lista empieza en 0, el usuario cuenta desde 1
        Ejemplar ejemplar = libro.ejemplarLibre();
        if (ejemplar == null) {
            return "No quedan ejemplares libres de \"" + libro.getTitulo() + "\".";
        }
        Prestamo prestamo = socio.pedirPrestamo(ejemplar); // el socio pide, el bibliotecario registra
        return bibliotecario.registrar(prestamo);
    }

    public String renovar(String codigoSocio, int numeroPrestamo) {
        Socio socio = biblioteca.buscarSocio(codigoSocio);
        if (socio == null) {
            return "No existe un socio con ese código.";
        }
        if (numeroPrestamo < 1 || numeroPrestamo > socio.getPrestamos().size()) {
            return "Ese préstamo no existe.";
        }
        Prestamo prestamo = socio.getPrestamos().get(numeroPrestamo - 1);
        prestamo.renovar();
        return "Renovado. Nueva fecha de devolución: " + prestamo.getFecha();
    }

    /** Devuelve null si el socio no existe (la vista lo distingue de una lista vacía). */
    public List<String> prestamosDe(String codigoSocio) {
        Socio socio = biblioteca.buscarSocio(codigoSocio);
        if (socio == null) {
            return null;
        }
        List<String> lineas = new ArrayList<>();
        int numero = 1;
        for (Prestamo prestamo : socio.getPrestamos()) {
            lineas.add(numero + ". " + tituloDe(prestamo.getEjemplar()) + ", ejemplar "
                    + prestamo.getEjemplar().getNumero() + ", devolver el " + prestamo.getFecha());
            numero++;
        }
        return lineas;
    }

    // El Ejemplar no conoce a su Libro (como en el diagrama), así que se busca en el catálogo.
    private String tituloDe(Ejemplar ejemplar) {
        for (Libro libro : catalogo) {
            if (libro.getEjemplares().contains(ejemplar)) { // contains = ¿está en la lista?
                return libro.getTitulo();
            }
        }
        return "(libro desconocido)";
    }
}
