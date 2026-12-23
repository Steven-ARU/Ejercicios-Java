package controlador;

import modelo.Contador;

/** El controlador: une la vista con el modelo. */
public class ContadorControlador {

    public void crearObjeto() {
        new Contador();
    }

    public int total() {
        return Contador.getTotalInstancias();
    }
}
