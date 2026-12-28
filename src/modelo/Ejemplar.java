package modelo;

/** Copia física de un libro. Solo el Libro puede crearla (composición). */
public class Ejemplar {

    private int numero;                // private: solo se usa dentro de esta clase
    private boolean libre = true;      // true = disponible; todo ejemplar nace libre

    // Sin "public" = visible solo dentro del paquete modelo (en la práctica, Libro)
    Ejemplar(int numero) {
        this.numero = numero;
    }

    // Método: devuelve el número del ejemplar
    public int getNumero() {
        return numero;
    }

    // Método: dice si el ejemplar está disponible (true) o prestado (false)
    public boolean estaLibre() {
        return libre;
    }

    // Método: cambia el estado del ejemplar (disponible o prestado)
    void setLibre(boolean libre) {     // paquete: solo Prestamo lo cambia
        this.libre = libre;
    }
}
