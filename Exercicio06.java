import java.util.Scanner;

public class Exercicio06 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);

        System.out.print("Digite a base (em cm): ");
        double base = leitor.nextDouble();

        System.out.print("Digite a altura (em cm): ");
        double altura = leitor.nextDouble();

        double area = base * altura;

        System.out.println("Área do retângulo: " + area + " cm²");

        leitor.close();
    }
}