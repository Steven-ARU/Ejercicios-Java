package controlador;

import modelo.Turno;

/** El controlador: une la vista con el modelo. */
public class TurnoControlador {

    public String emitir(String cliente) {
        Turno turno = new Turno(cliente);   // se crea el objeto
        return turno.detalle();
    }

    public int total() {
        return Turno.totalEmitidos();       // método estático: se llama con la clase
    }
}
