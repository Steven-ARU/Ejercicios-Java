package modelo;

/** Copia física de un libro. Solo el Libro puede crearla (composición). */
public class Ejemplar {

    private int numero;                // private: solo se usa dentro de esta clase
    private boolean libre = true;      // true = disponible; todo ejemplar nace libre

    // Sin "public" = visible solo dentro del paquete modelo (en la práctica, Libro)
    Ejemplar(int numero) {
        this.numero = numero;
    }

    public int getNumero() {
        return numero;
    }

    public boolean estaLibre() {
        return libre;
    }

    void setLibre(boolean libre) {     // paquete: solo Prestamo lo cambia
        this.libre = libre;
    }
}
