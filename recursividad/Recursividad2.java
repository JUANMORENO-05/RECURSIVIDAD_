import java.util.Scanner;

public class Recursividad2 {

    public static int fibonacci(int n) {
        if (n == 0) return 0;
        if (n == 1) return 1;
        return fibonacci(n - 1) + fibonacci(n - 2);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese el número de elemento que desea calcular: ");
        int n = sc.nextInt();
        System.out.println("El elemento " + n + " de la serie de Fibonacci es: " + fibonacci(n));
        sc.close();
    }
}