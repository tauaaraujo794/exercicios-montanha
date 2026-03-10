import java.util.Scanner;

// Nome: Tauã Araújo
// Matrícula: 1261930596

public class Exercicio01 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite o primeiro número: ");
        double num1 = scanner.nextDouble();

        System.out.print("Digite o segundo número: ");
        double num2 = scanner.nextDouble();

        System.out.println("Adição:        " + (num1 + num2));
        System.out.println("Subtração:     " + (num1 - num2));
        System.out.println("Multiplicação: " + (num1 * num2));
        System.out.println("Divisão:       " + (num1 / num2));

        scanner.close();
    }
}