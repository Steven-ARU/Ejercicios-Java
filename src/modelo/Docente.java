package modelo;

/**
 * Docente HEREDA de Persona (clase abstracta)
 * e IMPLEMENTA Pagable (interfaz).
 *
 * En HerenciaIIPA206, Docente tenía un método calcularSueldo() vacío,
 * sin cuerpo ni lógica real. Aquí sí lo implemento de verdad porque
 * ahora cumple el contrato de Pagable (calcularPago()). Y como ya no
 * hereda los atributos "sueltos" de PersonaPrivate, el constructor
 * llama a super(...) para que sea Persona quien guarde sus propios
 * datos (nombres, cédula, etc.).
 */
public class Docente extends Persona implements Pagable {

    private double valorHora;
    private int horasSemana;

    public Docente(String nombres, String apellidos, String cedula,
            String correo, String telefono,
            double valorHora, int horasSemana) {
        super(nombres, apellidos, cedula, correo, telefono);
        this.valorHora = valorHora;
        this.horasSemana = horasSemana;
    }

    @Override
    public String getRol() {
        return "Docente";
    }

    // Pago mensual aproximado: 4 semanas
    @Override
    public double calcularPago() {
        return valorHora * horasSemana * 4;
    }
}
