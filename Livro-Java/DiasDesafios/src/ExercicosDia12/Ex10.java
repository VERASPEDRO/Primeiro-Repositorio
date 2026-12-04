package ExercicosDia12;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Ex10 {
    //10.Crie uma lista de produtos e permita ao usuário remover um item informando a posição.
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        List<String> produtos = new ArrayList<>();

        System.out.println("Digite uma sequencia de 3 produtos");
        for (int i = 0; i < 3; i++) {
            produtos.add(entrada.nextLine());
        }
        int contador = 1;

        System.out.println("Lista de produtos completa");
        for (String produto : produtos) {
            System.out.println(contador + " - " + produto);
            contador++;
        }
        System.out.println("Remova um produto da Lista");
            int pocicao = entrada.nextInt();

            produtos.remove(pocicao-1);

        System.out.println("lista Atualizado");

        contador = 1;

        for (String produto : produtos) {

            System.out.println(contador + " - " +produto );
            contador++;
        }
    }
}