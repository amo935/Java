package ejercicio10;

import java.util.Scanner;

public class Ejercicio10 {

    // Función que comprueba si una fecha es correcta
    public static boolean fechaCorrecta(int dia, int mes, int anio) {

        if (mes < 1 || mes > 12 || dia < 1) {
            return false;
        }

        int diasMes;

        switch (mes) {
            case 4: case 6: case 9: case 11:
                diasMes = 30;
                break;

            case 2:
                // Comprobar si el año es bisiesto
                if ((anio % 4 == 0 && anio % 100 != 0) || anio % 400 == 0) {
                    diasMes = 29;
                } 
                
                else {
                    diasMes = 28;
                }
                break;

            default:
                diasMes = 31;
        }

        return dia <= diasMes;
    }

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        System.out.print("Introduce el día: ");
        int dia = teclado.nextInt();

        System.out.print("Introduce el mes: ");
        int mes = teclado.nextInt();

        System.out.print("Introduce el año: ");
        int anio = teclado.nextInt();

        if (fechaCorrecta(dia, mes, anio)) {
            System.out.println("La fecha es correcta.");
        } 
        
        else {
            System.out.println("La fecha no es correcta.");
        }

        teclado.close();
    

}

}

