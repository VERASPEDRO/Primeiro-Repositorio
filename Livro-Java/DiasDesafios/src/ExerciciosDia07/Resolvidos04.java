package ExerciciosDia07;

import java.util.Scanner;

public class Resolvidos04 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.print("Digite um numero: ");
        int numero = Integer.parseInt(entrada.nextLine());

        boolean dentrodaFaixa = numero >= 10 && numero <= 20;
        System.out.println("Estar entre 10 e 20: " + dentrodaFaixa);

        //Não existe em Java o formato 10 <= numero <= 20 que usamos na matemática. Toda faixa
        //precisa ser escrita como duas comparações unidas por &&.
    }
}
