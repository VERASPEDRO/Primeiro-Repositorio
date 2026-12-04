package ExerciciosDia07;

import java.util.Scanner;

public class Resolvidos01 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.println("Digite o primeiro numero: ");
        int a = Integer.parseInt(entrada.nextLine());

        System.out.println("Digite o segundo numero: ");
        int b = Integer.parseInt(entrada.nextLine());

        System.out.println("São iguais: " + (a==b));
        System.out.println("o primeiro e maior: " + (a > b));
        //Os parênteses em volta das comparações são necessários. Sem eles, o Java tentaria concatenar
        //antes de comparar.
    }
}
