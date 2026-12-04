package ExercicosDia12;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class Ex09 {
    //09.Crie uma lista de nomes e apresente-a em ordem alfabética inversa (dica: pesquise
    //Collections.reverse).
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        List<String>nomes = new ArrayList<>();
        System.out.println("Digite uma sequencia de 5 Nomes:");
        for (int i = 0; i < 5; i++) {
            nomes.add(entrada.nextLine());
        }
        Collections.reverse(nomes);
        for (String nome : nomes) {



            System.out.println(nome);

        }
    }

}
