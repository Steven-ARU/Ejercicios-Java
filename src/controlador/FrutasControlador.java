package controlador;

import modelo.Frutas;

public class FrutasControlador {

    private Frutas modelo = new Frutas();

    public String leer(int posicion) {
        return modelo.obtener(posicion);
    }
}