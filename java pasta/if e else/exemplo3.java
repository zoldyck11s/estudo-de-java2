import java.util.Scanner;

public class exemplo3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        // entrada de notas e frequencia
        System.out.println("Digite a nota 1 ");
        double n1 = scanner.nextDouble();
        System.out.println("Digite a nota 2 ");
        double n2 = scanner.nextDouble();
        System.out.println("Digite sua frequencia: ");
        double f = scanner.nextDouble();

        // calculo da medi
        double media = (n1 + n2) / 3;
        // resultado
        if (f < 75) {
            System.out.println("Reprovado por falta");

        } else {
            System.out.println("A media é: " + media);
            if (media >= 6) {
                System.out.println("aprovado");
            } else {
                System.out.println("Reprovado");
            }
        }

        scanner.close();

    }

}
