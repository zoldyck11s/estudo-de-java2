import java.util.Scanner;

public class NewMain {
    public static void main(String[] args) {
        int idade;
        String profissao;
        Scanner leia = new Scanner(System.in);
        System.out.println("digite sua idade: ");
        idade = leia.nextInt();
        System.out.print("Digite sua profissao: ");
        profissao = leia.next();
        System.out.println("Sua idade é: " + idade + " e sua profissao é " + profissao);

    }
}