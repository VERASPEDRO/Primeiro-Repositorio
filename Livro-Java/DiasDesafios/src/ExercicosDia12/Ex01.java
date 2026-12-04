package ExercicosDia12;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Ex01 {
    //1-Crie uma lista vazia, leia 3 produtos do teclado, adicione à lista e apresente-os
    //numerados.
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        List<String> produtos = new ArrayList<>();

        System.out.println("Informe 3 produtos");

        produtos.add(entrada.nextLine());
        produtos.add(entrada.nextLine());
        produtos.add(entrada.nextLine());

        for (int i = 0; i< produtos.size();i++){
            System.out.println((i + 1) + " - " + produtos.get (i));
        }
    }
}
