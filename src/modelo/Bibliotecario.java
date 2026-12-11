package modelo;

/** El Bibliotecario ES una Persona. Usa un Prestamo solo al registrarlo (dependencia). */
public class Bibliotecario extends Persona {

    private String turno;

    public Bibliotecario(String nombre, String turno) {
        super(nombre); // el padre guarda el nombre
        this.turno = turno;
    }

    // Prestamo llega solo como parámetro y no se guarda: eso es una dependencia.
    // Devuelve el texto; mostrarlo en pantalla es trabajo de la vista.
    public String registrar(Prestamo prestamo) {
        // "nombre" es private en Persona, así que se pide con getNombre() (heredado)
        return "Registrado por " + getNombre() + " (turno " + turno + "): "
                + prestamo.getSocio().getNombre() + " se lleva el ejemplar "
                + prestamo.getEjemplar().getNumero() + ". Devolver el " + prestamo.getFecha();
    }
}
