import java.util.Scanner;

public class Ejercicio18 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arreglo1 = new int[5];
        int[] arreglo2 = new int[5];
        int[] arreglo3 = new int[10];

        System.out.println("Primer arreglo:");

        for (int i = 0; i < 5; i++) {
            System.out.print("Ingrese el numero " + (i + 1) + ": ");
            arreglo1[i] = sc.nextInt();
        }

        System.out.println("Segundo arreglo:");

        for (int i = 0; i < 5; i++) {
            System.out.print("Ingrese el numero " + (i + 1) + ": ");
            arreglo2[i] = sc.nextInt();
        }

        for (int i = 0; i < 5; i++) {
            arreglo3[i] = arreglo1[i];
        }

        for (int i = 0; i < 5; i++) {
            arreglo3[i + 5] = arreglo2[i];
        }

        System.out.println("Arreglo unido:");

        for (int i = 0; i < 10; i++) {
            System.out.print(arreglo3[i] + " ");
        }

        sc.close();
    }
}