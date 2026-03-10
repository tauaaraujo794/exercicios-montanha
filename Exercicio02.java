import java.util.Scanner;

public class Exercicio02 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);

        // 1. Pedir os números (usando int agora)
        System.out.print("Digite X: ");
        int x = leitor.nextInt(); // nextInt lê números inteiros

        System.out.print("Digite Y: ");
        int y = leitor.nextInt();

        // 2. Fazer o cálculo do resto usando %
        int resto = x % y;

        // 3. Mostrar o resultado detalhado pro professor
        System.out.println("O resto da divisão de " + x + " por " + y + " é: " + resto);

        leitor.close();
    }
}