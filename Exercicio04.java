import java.util.Scanner;

// Nome: Tauã Araújo
// Matrícula: 1261930596

public class Exercicio04 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.print("Digite o salário: ");
        double atual = teclado.nextDouble();

        double reajustado = atual * 1.07;

        System.out.println("Salário antigo: R$ " + atual);
        System.out.println("Salário novo:   R$ " + reajustado);

        teclado.close();
    }
}