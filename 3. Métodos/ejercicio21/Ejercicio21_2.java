package ejercicio21;


import java.util.Scanner;

public class Ejercicio21_2 {

    static Scanner teclado = new Scanner(System.in);

    public static int menu() {
        System.out.println("Elige una opción: ");
        System.out.println("1. Circunferencia");
        System.out.println("2. Área");
        System.out.println("3. Volumen");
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
        return (4 / 3) * Math.PI * r * r * r;
    }

    public static void main(String[] args) {

        int opcion = menu();

        switch (opcion) {
            case 1:
                double r1 = pideRadio();
                System.out.println("La circunferencia es: " + circunferencia(r1));
                break;

            case 2:
                double r2 = pideRadio();
                System.out.println("El área es: " + area(r2));
                break;

            case 3:
                double r3 = pideRadio();
                System.out.println("El volumen es: " + volumen(r3));
                break;

            default:
                System.out.println("Opción no válida.");
        }
    }
}

