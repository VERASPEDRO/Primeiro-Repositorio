package ExerciciosDia05;

import java.util.Scanner;

public class Ex05 {
    public static void main(String[] args) {
        //       5. Crie um programa que leia um valor em reais e a cotação do dólar e apresente o valor convertido.

        Scanner entrada04 = new Scanner(System.in);
        System.out.printf("Quantos reais vc tem ? ");
        double valorReal = Double.parseDouble(entrada04.nextLine());
        System.out.printf("Qual e a cotação do dolar ? ");
        double cotacaoDolar = Double.parseDouble(entrada04.nextLine());
        double valorConvertido = valorReal / cotacaoDolar ;
        System.out.printf("o valor convertido : %.2f ", valorConvertido);
        entrada04.close();
    }
}
