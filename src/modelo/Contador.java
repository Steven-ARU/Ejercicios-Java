package modelo;

public class Contador {
    private static int totalInstancias = 0;  // compartido por todos los objetos

    public Contador() {
        totalInstancias++;                   // sube con cada objeto nuevo
    }

    public static int getTotalInstancias() {
        return totalInstancias;
    }
}
