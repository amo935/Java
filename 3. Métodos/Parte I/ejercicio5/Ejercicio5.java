package ejercicio5;

import java.util.Scanner;

public class Ejercicio5 {

    // Creamos una función que convierte millas a kilómetros
    public static double millas_a_kilometros(int a) {
        return a * 1.60934;
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        
        // Pedimos al usuario las millas
        System.out.print("Introduce la cantidad de millas: ");
        int millas = input.nextInt();
        
        // Llamamos a la función con el valor obtenido
        double kilometros = millas_a_kilometros(millas);
        
        // Mostramos por pantalla el resultado
        System.out.println(millas + " millas equivalen a " + 
        kilometros + " kilómetros.");

        input.close();
    }
}



