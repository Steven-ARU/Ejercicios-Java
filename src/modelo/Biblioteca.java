package modelo;

import java.util.ArrayList;
import java.util.List;

/** La Biblioteca reúne socios (agregación): si cierra, los socios siguen existiendo. */
public class Biblioteca {

    private String nombre;
    private List<Socio> socios = new ArrayList<>(); // los socios se crean afuera y se agregan aquí

    public Biblioteca(String nombre) {
        this.nombre = nombre;
    }

    // Método: agrega un socio a la biblioteca
    public void inscribir(Socio socio) {
        socios.add(socio);
    }

    // Método: busca un socio por su código; devuelve null si no existe
    public Socio buscarSocio(String codigo) {
        for (Socio socio : socios) {
            if (socio.getCodigo().equals(codigo)) { // equals compara textos (no uses ==)
                return socio;
            }
        }
        return null; // no se encontró
    }

    // Método: devuelve el nombre de la biblioteca
    public String getNombre() {
        return nombre;
    }

    // Método: devuelve la lista de socios
    public List<Socio> getSocios() {
        return socios;
    }
}
