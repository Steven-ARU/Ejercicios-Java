package modelo;

/** Clase abstracta: no se puede hacer "new Persona()"; solo sirve de padre. */
public abstract class Persona {

    // private: solo esta clase lo ve; las hijas lo piden con getNombre()
    private String nombre;

    public Persona(String nombre) {
        this.nombre = nombre; // this = "este objeto"; guarda el dato recibido
    }

    public String getNombre() {
        return nombre;
    }
}
