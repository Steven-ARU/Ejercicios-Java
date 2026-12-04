package modelo;

/**
 * CLASE ABSTRACTA.
 * No se puede hacer "new Persona()". Sirve de base para las clases hijas.
 * - Puede tener atributos y métodos con código (imprimir).
 * - Puede tener métodos abstractos (getRol): las hijas DEBEN escribirlos.
 * Aquí también implementa la interfaz Validable.
 *
 * Cambio grande respecto a HerenciaIIPA206: allá Persona y PersonaPrivate
 * eran clases normales, se podían crear con "new Persona(...)" sin
 * problema. Aquí la vuelvo abstracta a propósito, porque no tiene
 * sentido crear una Persona "genérica": siempre es un Estudiante o un
 * Docente. Por lo mismo ya no tiene setters sueltos como
 * PersonaPrivate; los datos se cargan una sola vez por constructor.
 */
public abstract class Persona implements Validable {

    private String nombres;
    private String apellidos;
    private String cedula;
    private String correo;
    private String telefono;

    public Persona(String nombres, String apellidos, String cedula,
            String correo, String telefono) {
        this.nombres = nombres;
        this.apellidos = apellidos;
        this.cedula = cedula;
        this.correo = correo;
        this.telefono = telefono;
    }

    // Método abstracto: no tiene código, cada hija lo define a su manera
    // Esto es nuevo: en HerenciaIIPA206 no había nada que obligara a
    // Docente/Estudiante a decir quiénes son; acá sí, es obligatorio.
    public abstract String getRol();

    // Método normal: todas las hijas lo heredan
    public void imprimir() {
        System.out.println("[" + getRol() + "] " + nombres + " " + apellidos
                + " | Cédula: " + cedula + " | Correo: " + correo);
    }

    // Antes esto era validarCedula(), con un bucle recorriendo char por
    // char y mostrando el resultado con JOptionPane (y encima repetido
    // dos veces, en Persona Y en PersonaPrivate). Ahora cumplo el
    // contrato de Validable usando el regex de Validador, y devuelvo
    // boolean en vez de mostrar un mensaje yo misma.
    @Override
    public boolean validar() {
        return Validador.cedulaValida(cedula)
                && Validador.correoValido(correo)
                && Validador.telefonoValido(telefono);
    }

    public String getNombres() { return nombres; }
    public String getApellidos() { return apellidos; }
    public String getCedula() { return cedula; }
    public String getCorreo() { return correo; }
    public String getTelefono() { return telefono; }
}
