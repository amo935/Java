package ejercicio8;


import java.util.Scanner;

public class Ejercicio8 {

    // Función que calcula la suma de 1 hasta n
    public static int suma1aN(int n) {
        int suma = 0;

        for (int i = 1; i <= n; i++) {
            suma = suma + i;
        }

        return suma;
    }

    // Función que calcula el producto de 1 hasta n
    public static int producto1aN(int n) {
        int producto = 1;

        for (int i = 1; i <= n; i++) {
            producto = producto * i;
        }

        return producto;
    }

    // Función que calcula el valor intermedio entre 1 y n
    public static double intermedio1aN(int n) {
        return (1 + n) / 2.0;
    }

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        System.out.print("Introduce un número entero N: ");
        int n = teclado.nextInt();

        int suma = suma1aN(n);
        int producto = producto1aN(n);
        double intermedio = intermedio1aN(n);

        System.out.println("El sumatorio de 1 a " + n + " es: " + suma);
        System.out.println("El productorio de 1 a " + n + " es: " + producto);
        System.out.println("El valor intermedio entre 1 y " + n + " es: " 
        + intermedio);

        teclado.close();
    }
}

