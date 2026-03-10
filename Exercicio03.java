import java.util.Scanner;

public class Exercicio03 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);

        // A dica do professor: declarando a constante
        final double COTACAO = 4.95;

        System.out.print("Digite o valor em dólar: ");
        double dolar = leitor.nextDouble();

        // Fazendo a conversão
        double reais = dolar * COTACAO;

        // Mostrando o resultado
        System.out.println("Valor convertido: R$ " + reais);

        leitor.close();
    }
}