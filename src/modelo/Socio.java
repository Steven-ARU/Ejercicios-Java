package modelo;

import java.util.ArrayList;
import java.util.List;

/** Un Socio ES una Persona (herencia) y puede tener 0..* préstamos. */
public class Socio extends Persona { // Herencia: extends = hereda nombre y getNombre() de Persona

    private String codigo;
    private List<Prestamo> prestamos = new ArrayList<>(); // empieza vacía = 0 préstamos

    public Socio(String nombre, String codigo) {
        super(nombre); // super = llama al constructor del padre (Persona) para guardar el nombre
        this.codigo = codigo;
    }

    // Método: devuelve el préstamo, o null si el ejemplar ya está prestado
    public Prestamo pedirPrestamo(Ejemplar ejemplar) {
        if (!ejemplar.estaLibre()) { // "!" = NO; si no está libre, no se presta
            return null;
        }
        Prestamo prestamo = new Prestamo(this, ejemplar); // this = este mismo socio
        prestamos.add(prestamo);
        return prestamo;
    }

    // Método: devuelve el código del socio
    public String getCodigo() {
        return codigo;
    }

    // Método: devuelve la lista de préstamos del socio
    public List<Prestamo> getPrestamos() {
        return prestamos;
    }
}
