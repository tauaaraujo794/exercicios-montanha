import java.util.Scanner;

// Nome: Tauã Araújo
// Matrícula: 1261930596

public class Exercicio03 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);

        final double COTACAO = 4.95;

        System.out.print("Digite o valor em dólar: ");
        double dolar = leitor.nextDouble();

        double reais = dolar * COTACAO;

        System.out.println("Valor convertido: R$ " + reais);

        leitor.close();
    }
}