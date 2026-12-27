package controlador;

import modelo.Frutas;

public class FrutasControlador {

    private Frutas modelo = new Frutas();

    public String leer(int posicion) {
        String mensaje = "";
        try {
            mensaje = modelo.obtener(posicion);
        } catch (ArrayIndexOutOfBoundsException e) {
            mensaje = "Error: el índice no existe.";
        } finally {
            mensaje += "\nOperación de lectura finalizada";
        }
        return mensaje;
    }
}
