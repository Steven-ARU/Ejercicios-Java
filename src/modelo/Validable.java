package modelo;

/**
 * INTERFAZ = CONTRATO.
 * Dice QUÉ se debe hacer, pero no CÓMO. Cada clase que la implemente
 * está obligada a escribir el método validar().
 *
 * Esto es nuevo respecto a HerenciaIIPA206: allá no existía ninguna
 * interfaz, cada clase (Persona, PersonaPrivate) traía su propio
 * validarCedula() suelto y mostraba el resultado directo con
 * JOptionPane. Aquí separo el "qué" (el contrato) del "cómo" (lo
 * implementa cada clase), y en vez de mostrar un mensaje devuelvo
 * un boolean: quien use esto decide qué hacer con el resultado.
 */
public interface Validable {

    // Método abstracto (sin código): las clases hijas lo implementan
    boolean validar();

    // Método default (Java 8+): ya trae código, las clases pueden usarlo tal cual
    // Esto tampoco existía antes; lo agrego para no repetir el if/else
    // "Correcto"/"Incorrecto" en cada lugar donde se necesite el texto.
    default String resultado() {
        return validar() ? "Correcto" : "Incorrecto";
    }
}
