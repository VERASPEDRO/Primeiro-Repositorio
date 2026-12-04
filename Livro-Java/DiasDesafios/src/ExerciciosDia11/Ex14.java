package ExerciciosDia11;

import java.util.Scanner;

public class Ex14 {
    //14.Leia uma frase e use split para criar uma lista com as palavras, apresentando quantas
    //palavras existem.
    public static void main(String[] args) {
        Scanner entrada =new Scanner(System.in);

        System.out.println("Digite um texto");
        String texto = entrada.nextLine().strip();

        String [] partes = texto.split(" ");
        System.out.println("Quantidade de palavras: " + partes.length);
    }


}
