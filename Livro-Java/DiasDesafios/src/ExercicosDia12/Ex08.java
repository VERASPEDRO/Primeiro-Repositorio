package ExercicosDia12;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class Ex08 {
    //08. Crie uma lista de nomes e apresente-a em ordem alfabética
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        List<String> nomes = new ArrayList<>();

        System.out.println("Digite uma sequencia de 4 nomes");

        for (int i = 0; i < 4; i++ ){
            nomes.add(entrada.nextLine());
        }

            Collections.sort(nomes);

        for (String nome : nomes)

            System.out.println(nome);

    }
}
