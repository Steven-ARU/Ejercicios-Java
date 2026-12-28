package modelo;

/** Clase abstracta: no se puede hacer "new Persona()"; solo sirve de padre. */
public abstract class Persona { // Clase abstracta: no se puede instanciar; es el padre de la herencia

    // private: solo esta clase lo ve; las hijas lo piden con getNombre()
    private String nombre;

    public Persona(String nombre) {
        this.nombre = nombre; // this = "este objeto"; guarda el dato recibido
    }

    // Método (lo heredan Socio y Bibliotecario): devuelve el nombre; las hijas lo piden con este método porque nombre es private
    public String getNombre() {
        return nombre;
    }
}
