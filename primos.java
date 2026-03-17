import java.util.Scanner;

public class NumeroPrimo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Introduce un número: ");
        int numero = scanner.nextInt();
        
        if (esPrimo(numero)) {
            System.out.println(numero + " es un número primo.");
        } else {
            System.out.println(numero + " no es un número primo.");
        }
    }

    public static boolean esPrimo(int n) {
        // Los números menores o iguales a 1 no son primos
        if (n <= 1) {
            return false;
        }
        // Comprobar divisores desde 2 hasta la raíz cuadrada de n
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) {
                return false; // Se encontró un divisor, no es primo
            }
        }
        return true; // No se encontraron divisores, es primo
    }
}
