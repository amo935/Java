package ejercicio13;

import java.util.Scanner;

public class Ejercicio13 {

    // Función que calcula el porcentaje de descuento
    public static double calcularDescuento(double precioOriginal, double precioFinal) {
        return ((precioOriginal - precioFinal) / precioOriginal) * 100;
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Introduce el precio sin descuento: ");
        double precioOriginal = input.nextDouble();

        System.out.print("Introduce el precio con descuento: ");
        double precioFinal = input.nextDouble();

        double descuento = calcularDescuento(precioOriginal, precioFinal);

        System.out.println("El descuento aplicado es del " + descuento + "%");

        input.close();
    }
}



