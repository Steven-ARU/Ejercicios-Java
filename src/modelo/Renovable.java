package modelo;

/** Interfaz: lista lo que una clase DEBE hacer, sin decir cómo. */
public interface Renovable {

    // Método abstracto: solo la firma, sin cuerpo; cada clase que la use escribe su propio renovar()
    void renovar();
}
