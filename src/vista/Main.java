package vista;

import controlador.DivisionControlador;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        DivisionControlador controlador = new DivisionControlador();
        Scanner teclado = new Scanner(System.in);
        try {
            System.out.print("Dividendo: ");
            int dividendo = teclado.nextInt();
            System.out.print("Divisor: ");
            int divisor = teclado.nextInt();
            System.out.println(controlador.dividir(dividendo, divisor));
        } catch (InputMismatchException e) {
            System.out.println("Error: debe ingresar números enteros.");
        }
    }
}
