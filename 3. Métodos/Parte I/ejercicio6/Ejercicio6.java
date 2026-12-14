package ejercicio6;

import java.util.Scanner;

public class Ejercicio6 {

    static Scanner teclado = new Scanner(System.in);

    public static double precioConIVA(double conversion) {
        return conversion * 1.21;
    }

    public static void main(String[] args) {

        double precio;

        for (int i = 1; i <= 5; i++) {
            System.out.print("Introduce el precio " + i + ": ");
            precio = teclado.nextDouble();

            System.out.println("Precio con IVA: "
                    + precioConIVA(precio) + " euros");
        }

        teclado.close();
    }
}
