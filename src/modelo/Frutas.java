package modelo;

public class Frutas {

    private final String[] frutas = {"Manzana", "Pera", "Uva"};

    public String obtener(int posicion) {
        return frutas[posicion];
    }
}
