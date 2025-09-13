import java.util.Scanner;

public class exemplo1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        // pedindo numero pro usuario
        System.out.print("Digite um número: ");
        int numero = scanner.nextInt();
        // verificação
        if (numero % 2 == 0) {
            System.out.println("O numero " + numero + " é par");
        } else {
            System.out.println("o numero " + numero + " é impar");

        }

    }
}