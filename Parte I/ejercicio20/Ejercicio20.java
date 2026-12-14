package ejercicio20;

public class Ejercicio20 {

    public static void tablaMultiplicar(int num) {
        for (int i = 1; i <= 10; i++) {
            System.out.println(num + " x " + i + " = " + (num * i));
        }
    }

    public static void main(String[] args) {

        for (int i = 1; i <= 10; i++) {
            System.out.println("Tabla del " + i);
            tablaMultiplicar(i);
            System.out.println();
        }
    }
}

