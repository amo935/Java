package ejercicio21;

import java.util.Scanner;

public class Ejercicio21_3 {

    static Scanner teclado = new Scanner(System.in);

    public static int menu() {
        System.out.println("Elige una opción: ");
        System.out.println("1. Circunferencia");
        System.out.println("2. Área");
        System.out.println("3. Volumen");
        System.out.println("4. Todas");
        return teclado.nextInt();
    }

    public static double pideRadio() {
        System.out.print("Introduce el radio: ");
        return teclado.nextDouble();
    }

    public static double circunferencia(double r) {
        return 2 * Math.PI * r;
    }

    public static double area(double r) {
        return Math.PI * r * r;
    }

    public static double volumen(double r) {
        return (4.0 / 3.0) * Math.PI * r * r * r;
    }

    public static void main(String[] args) {

        int opcion = menu();
        double radio;

        switch (opcion) {
            case 1:
                radio = pideRadio();
                System.out.println("La circunferencia es: " + circunferencia(radio));
                break;

            case 2:
                radio = pideRadio();
                System.out.println("El área es: " + area(radio));
                break;

            case 3:
                radio = pideRadio();
                System.out.println("El volumen es: " + volumen(radio));
                break;

            case 4:
                radio = pideRadio();
                System.out.println("La circunferencia es: " + circunferencia(radio));
                System.out.println("El área es: " + area(radio));
                System.out.println("El volumen es: " + volumen(radio));
                break;

            default:
                System.out.println("Opción no válida.");
        }
    }
}

