import java.util.Scanner;

public class RECURSIVIDAD3 {

    // Método recursivo
    public static long factorial(int n) {
        if (n == 0 || n == 1) { // Caso base
            return 1;
        } else { // Llamada recursiva
            return n * factorial(n - 1);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese un número entero positivo: ");
        int n = sc.nextInt();

        long resultado = factorial(n);
        System.out.println("El factorial de " + n + " es: " + resultado);

        sc.close();
    }
}
