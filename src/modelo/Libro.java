package modelo;

import java.util.ArrayList;
import java.util.List;

/** Un libro del catálogo. Tiene 1..* ejemplares (composición). */
public class Libro {

    private String titulo;
    // List = lista que crece sola; <Ejemplar> = solo guarda objetos Ejemplar
    private List<Ejemplar> ejemplares = new ArrayList<>();

    public Libro(String titulo) {
        this.titulo = titulo;
        agregarEjemplar(1); // siempre nace con 1 ejemplar: eso es el "1" de 1..*
    }

    // Método: crea un Ejemplar y lo guarda en la lista del libro
    public void agregarEjemplar(int numero) {
        ejemplares.add(new Ejemplar(numero)); // el libro crea y es dueño de sus ejemplares
    }

    // Método: devuelve un ejemplar que no esté prestado, o null si no queda ninguno
    public Ejemplar ejemplarLibre() {
        for (Ejemplar ejemplar : ejemplares) { // recorre la lista uno por uno
            if (ejemplar.estaLibre()) {
                return ejemplar;               // devuelve el primero libre y termina
            }
        }
        return null; // null = "nada"; ninguno estaba libre
    }

    // Método: devuelve el título del libro
    public String getTitulo() {
        return titulo;
    }

    // Método: devuelve la lista de ejemplares del libro
    public List<Ejemplar> getEjemplares() {
        return ejemplares;
    }
}
