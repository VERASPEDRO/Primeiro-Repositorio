package ExercicosDia12;

import java.util.Scanner;

public class Ex14 {
    //14.Leia uma frase e use split para criar uma lista com as palavras, apresentando quantas
    //palavras existem.
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        System.out.println("Digite uma frase");

        String frases = entrada.nextLine();

    String [] quantidade = frases.split("\\s+");

        System.out.println("Quantidade de palavra que tem na frase: " + quantidade.length);



    }
}
