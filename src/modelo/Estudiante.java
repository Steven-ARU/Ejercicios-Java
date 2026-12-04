package modelo;

/**
 * Nota sobre el cambio: en HerenciaIIPA2026 esta clase tenía su propio
 * método validarMatricula(), que cortaba el String a mano con
 * substring() y mostraba el JOptionPane ahí mismo. Aquí ese trabajo
 * se lo paso a Validador.matriculaValida() (con regex) y solo devuelvo
 * un boolean, cumpliendo el validar() que pide Validable.
 */
public class Estudiante extends Persona {

    private String carrera;
    private int nivel;
    private String nroMatricula;

    public Estudiante(String nombres, String apellidos, String cedula,
            String correo, String telefono,
            String carrera, int nivel, String nroMatricula) {
        super(nombres, apellidos, cedula, correo, telefono);
        this.carrera = carrera;
        this.nivel = nivel;
        this.nroMatricula = nroMatricula;
    }

    @Override
    public String getRol() {
        return "Estudiante";
    }

    // Se valida lo de Persona (super.validar()) Y además la matrícula.
    // Esto es nuevo: HerenciaIIPA2026 llamaba validarMatricula() por su
    // cuenta, sin encadenarlo primero con la validación de Persona.
    @Override
    public boolean validar() {
        return super.validar()
                && Validador.matriculaValida(nroMatricula, nivel, getCedula());
    }

    public String getCarrera() { return carrera; }
    public int getNivel() { return nivel; }
    public String getNroMatricula() { return nroMatricula; }
}
