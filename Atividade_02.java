import java.util.Scanner;

public class Atividade_02 {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        //Entrada
        System.out.println("digite a temperatura em celsius");
        Double celsius = input.nextDouble();

        //processamento
        double fahrenheit = ((celsius * 9) / 5) + 32;
        double kelvin = celsius + 273.15;

        //Saida
        System.out.printf("\nTemperatura em Celsius: %.1f C", celsius);
        System.out.printf("\ntemperatura em fahrenheit: %.1f F", fahrenheit);
        System.out.printf("\nTemperatura em kelvin: %.2f K", kelvin);
    }
}
