package modelo;

public class Conversor {
    // Sobrecarga: mismo nombre, distinto tipo de parámetro
    public static double convertir(double celsius) {   // Celsius a Fahrenheit
        return celsius * 9 / 5 + 32;
    }

    public static double convertir(int metros) {       // metros (enteros) a kilómetros
        return metros / 1000.0;
    }
}
