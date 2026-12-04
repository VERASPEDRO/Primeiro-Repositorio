package ExerciciosDia11;

import java.util.Scanner;

public class ExResolvidos04 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner (System.in);

        System.out.println("Digite o seu nome completo: ");
        String nome = entrada.nextLine().strip();

        String [] palavras = nome.split(" ");
        String inicias = "";

        for (String palavra : palavras){
            if (!palavra.isBlank()){
                inicias += palavra.toUpperCase().charAt(0) + ".";

            }
        }
        System.out.println("Iniciais: " + inicias);
        entrada.close();
    }
}
