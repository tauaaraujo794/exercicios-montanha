import java.util.Scanner;

public class Exercicio07 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.print("Distância percorrida (km): ");
        double distancia = scan.nextDouble();

        System.out.print("Combustível gasto (litros): ");
        double litros = scan.nextDouble();

        double consumoMedio = distancia / litros;

        System.out.printf("Consumo médio: %.1f km/l\n", consumoMedio);

        scan.close();
    }
}