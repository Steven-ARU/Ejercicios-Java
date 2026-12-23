package modelo;

public class Turno {
    private static int ultimo = 0;   // static: uno solo, compartido por todos
    private int numero;              // de cada objeto
    private String cliente;          // de cada objeto

    public Turno(String cliente) {
        ultimo++;                    // el contador de la clase sube
        this.numero = ultimo;        // este turno guarda su número
        this.cliente = cliente;
    }

    public String detalle() {
        return "Turno " + numero + ": " + cliente;
    }

    public static int totalEmitidos() {  // se llama con Turno.totalEmitidos()
        return ultimo;
    }
}
