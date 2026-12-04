package modelo;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * EXPRESIONES REGULARES (regex).
 * Un patrón describe cómo debe verse un texto. Se compila una sola vez
 * (Pattern) y se compara con el texto (Matcher).
 *
 * Esta clase completa es nueva, no existía nada así en HerenciaIIPA206.
 * Allá la validación de cédula estaba repetida (copiada y pegada) dentro
 * de Persona Y de PersonaPrivate, con un for recorriendo char por char;
 * y la de matrícula estaba metida directo en Estudiante.validarMatricula(),
 * cortando el String a mano con substring() y mostrando el JOptionPane
 * ahí mismo. Aquí centralizo todo en un solo lugar con regex, y esta
 * clase ya NO muestra ningún mensaje: solo valida y devuelve boolean,
 * quien la llame decide si avisa algo o no.
 */
public final class Validador {

    // 10 dígitos: provincia 01-24, tercer dígito de 0 a 5, y 7 dígitos más
    private static final Pattern CEDULA =
            Pattern.compile("^(0[1-9]|1\\d|2[0-4])[0-5]\\d{7}$");

    // algo@dominio.ext
    private static final Pattern CORREO =
            Pattern.compile("^[\\w.+-]+@[\\w-]+(\\.[\\w-]+)+$");

    // Celular de Ecuador: 09 + 8 dígitos
    private static final Pattern TELEFONO =
            Pattern.compile("^09\\d{8}$");

    // Matrícula: carrera(4) jornada(1) nivel(1) últimos 3 de cédula(3) año(2)
    // Ejemplo: TSDS N 2 132 26 -> TSDSN213226
    // Los paréntesis ( ) crean GRUPOS para sacar cada parte
    // (antes esto se sacaba con substring(0,4), substring(5,6), etc. a
    // mano en Estudiante; ahora el regex hace el corte solo)
    private static final Pattern MATRICULA =
            Pattern.compile("^(TSDS|TIOT)([NVM])([1-4])(\\d{3})26$",
                    Pattern.CASE_INSENSITIVE);

    private Validador() {
    }

    public static boolean correoValido(String correo) {
        return correo != null && CORREO.matcher(correo).matches();
    }

    public static boolean telefonoValido(String telefono) {
        return telefono != null && TELEFONO.matcher(telefono).matches();
    }

    /** Primero el formato con regex, luego el dígito verificador.
     *  El cálculo del dígito verificador (módulo 10) es el mismo que ya
     *  tenía HerenciaIIPA206; lo que cambia es que antes solo se medía
     *  cedula.length() == 10, y ahora el Pattern revisa además que
     *  empiece con una provincia válida antes de hacer la suma. */
    public static boolean cedulaValida(String cedula) {
        if (cedula == null || !CEDULA.matcher(cedula).matches()) {
            return false;
        }
        int suma = 0;
        for (int i = 0; i < 9; i++) {
            int d = cedula.charAt(i) - '0';
            if (i % 2 == 0) {
                d *= 2;
                if (d > 9) {
                    d -= 9;
                }
            }
            suma += d;
        }
        int verificador = (10 - suma % 10) % 10;
        return verificador == cedula.charAt(9) - '0';
    }

    /** Usa los grupos del regex para comparar nivel y cédula.
     *  Este método reemplaza directamente a Estudiante.validarMatricula()
     *  de HerenciaIIPA206: ya no corto el String a mano con substring(),
     *  el Matcher me entrega cada parte (carrera, jornada, nivel, los 3
     *  últimos dígitos de la cédula) ya separada con group(). */
    public static boolean matriculaValida(String matricula, int nivel, String cedula) {
        if (matricula == null || cedula == null || cedula.length() != 10) {
            return false;
        }
        Matcher m = MATRICULA.matcher(matricula);
        if (!m.matches()) {
            return false;
        }
        int nivelMatricula = Integer.parseInt(m.group(3));
        String ultimos3 = cedula.substring(7);
        return nivelMatricula == nivel && m.group(4).equals(ultimos3);
    }
}
