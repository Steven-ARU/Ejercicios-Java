package modelo;

/** El Bibliotecario ES una Persona. Usa un Prestamo solo al registrarlo (dependencia). */
public class Bibliotecario extends Persona { // Herencia: extends = hereda nombre y getNombre() de Persona

    private String turno;

    public Bibliotecario(String nombre, String turno) {
        super(nombre); // el padre guarda el nombre
        this.turno = turno;
    }

    // Método: registra un préstamo y devuelve el texto del registro.
    // Prestamo llega solo como parámetro y no se guarda: eso es una dependencia.
    // Devuelve el texto; mostrarlo en pantalla es trabajo de la vista.
    public String registrar(Prestamo prestamo) {
        // Método heredado de Persona: "nombre" es private, así que se pide con getNombre()
        return "Registrado por " + getNombre() + " (turno " + turno + "): "
                + prestamo.getSocio().getNombre() + " se lleva el ejemplar "
                + prestamo.getEjemplar().getNumero() + ". Devolver el " + prestamo.getFecha();
    }
}
