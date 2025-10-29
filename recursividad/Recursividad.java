import java.util.Scanner;

public class Recursividad {

     */
    public static int sumarHastaN(int n) {
        // Validación: número inválido
        if (n < 1) {
            throw new IllegalArgumentException("El número debe ser mayor o igual a 1");
        }

        // Caso base
        if (n == 1) {
            return 1;
        } else {
            // Llamada recursiva
            return n + sumarHastaN(n - 1);
        }
    }

    /**
     * Método principal: ejecuta el programa
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("=== SUMA RECURSIVA DE 1 HASTA N ===");
        System.out.print("Ingrese un número entero positivo: ");

        int numero = sc.nextInt();

        try {
            int resultado = sumarHastaN(numero);
            System.out.println("La suma de los números del 1 al " + numero + " es: " + resultado);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }

        sc.close();
    }
}
