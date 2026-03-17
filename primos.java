import java.util.Scanner;
public class primos {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n, i, cont = 0;

        System.out.print("Introduce un número: ");
        n = sc.nextInt();

        if (n > 1) {
            i = 2;
            while (i < n) {
                if (n % i == 0) {
                    cont++;
                }
                i++;
            }

            if (cont == 0) {
                System.out.println(n + " es primo.");
            } else {
                System.out.println(n + " NO es primo.");
            }
        } else {
            System.out.println("No es primo (debe ser mayor a 1).");
        }
    }
}
