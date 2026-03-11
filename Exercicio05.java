import java.util.Scanner;

// Nome: Tauã Araújo
// Matrícula: 1261930596

public class Exercicio05 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Digite a nota 1: ");
        double n1 = input.nextDouble();

        System.out.print("Digite a nota 2: ");
        double n2 = input.nextDouble();

        System.out.print("Digite a nota 3: ");
        double n3 = input.nextDouble();

        double media = (n1 + n2 + n3) / 3;

        System.out.printf("Média: %.2f\n", media);

        input.close();
    }
}