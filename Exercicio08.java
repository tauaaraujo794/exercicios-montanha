import java.util.Scanner;

public class Exercicio08 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.print("Digite a temperatura em Celsius: ");
        double celsius = entrada.nextDouble();

        // Fórmulas de conversão
        double fahrenheit = (celsius * 9.0 / 5.0) + 32;
        double kelvin = celsius + 273.15;

        // Exibindo os resultados
        System.out.println("Fahrenheit: " + fahrenheit + " °F");
        System.out.println("Kelvin:     " + kelvin + " K");

        entrada.close();
    }
}