package ExeerciciosDia10;

import java.util.Scanner;

public class Ex02 {
    //Crie um método converterCelsius que receba uma temperatura em Celsius e
    //devolva em Fahrenheit.
        static double converterCelsius (double celsius){
            return (celsius * 1.8) + 32;
    }

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        System.out.println("Informe a temperatura");
        double celsius = Double.parseDouble(entrada.nextLine());

        double fahrenheit = converterCelsius(celsius);

        System.out.println("temperatura em Fahrenheit: " + fahrenheit);


        entrada.close();

    }
}
