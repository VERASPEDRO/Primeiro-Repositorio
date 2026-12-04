package ExeerciciosDia10;

import java.util.Scanner;

public class ExResolvidos05 {

    static double calcularIMC (double peso, double altura){
        return peso / (altura * altura);
    }
    static String classificarIMC(double imc){
        if (imc< 18.5){
            return "Abaixo do peso";
        }
        if (imc <25){
            return "peso normal";
        }
        if (imc <30 ) {
            return "sobrepeso";
        }
        return "Obessidade";
    }

    public static void main(String[] args) {
        Scanner scanner =  new Scanner(System.in);

        System.out.println("Digite o seu peso em kg: ");
        double peso =Double.parseDouble(scanner.nextLine());

        System.out.println("Digite a sua altura em metros:");
        double altura = Double.parseDouble(scanner.nextLine());

        double imc = calcularIMC(peso, altura);

        System.out.printf("IMC: %2.f%n", imc);
        System.out.println("Classificação: " + classificarIMC(imc));

        scanner.close();
    }
}
