package modelo;

/**
 * Otra interfaz. Una clase puede implementar VARIAS interfaces,
 * pero solo puede heredar de UNA clase.
 * Solo los que cobran un sueldo (Docente) la implementan; Estudiante no.
 *
 * Interfaz nueva: no existía en HerenciaIIPA206. En Docente tenía un
 * método calcularSueldo() sin cuerpo (vacío), sin ningún contrato
 * detrás. Aquí la convierto en una interfaz aparte justo porque no
 * todas las Personas cobran: así Docente puede extender Persona E
 * implementar Pagable al mismo tiempo, y Estudiante se queda sin
 * este "poder" porque no le corresponde.
 */
public interface Pagable {
    double calcularPago();
}
