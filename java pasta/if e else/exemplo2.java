
import java.util.Scanner;

public class exemplo2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        // pedindo a idade
        System.out.print("Digite sua idade");
        int idade = scanner.nextInt();
        // verificando
        if (idade < 18) {
            System.out.println("MENOIA");
        } else {
            System.out.println("CLT");
        }
    }

}
