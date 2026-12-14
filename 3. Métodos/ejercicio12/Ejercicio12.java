package ejercicio12;

import java.util.Scanner;

public class Ejercicio12 {

    // Función que convierte kilómetros a millas
    public static double ConversionMillas(double kilometros) {
        return kilometros / 1.60934;
    }

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        System.out.print("Introduce una cantidad de kilómetros: ");
        double kilometros = teclado.nextDouble();

        double millas = ConversionMillas(kilometros);

        System.out.println(kilometros + " kilómetros equivalen a " + millas + " millas.");

        teclado.close();
    }
}


