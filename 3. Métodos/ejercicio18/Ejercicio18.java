package ejercicio18;

import java.util.Scanner;

public class Ejercicio18 {

    static Scanner teclado = new Scanner(System.in);

    public static char saberLetra(int dni) {

        String letras = "TRWAGMYFPDXBNJZSQVHLCKE";

        int resto = dni % 23;

        return letras.charAt(resto);
    }

    public static void main(String[] args) {

        System.out.print("Introduce tu número de DNI: ");
        int dni = teclado.nextInt();

        char letra = saberLetra(dni);

        System.out.println("La letra del DNI es: " + letra);

        teclado.close();
    }
}
