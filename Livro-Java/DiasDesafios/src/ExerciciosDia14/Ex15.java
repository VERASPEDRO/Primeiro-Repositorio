package ExerciciosDia14;

import java.util.ArrayList;
import java.util.Scanner;

public class Ex15 {
    //15-Crie um programa que leia 5 nomes, guarde em uma lista e apresente o maior nome (o
    //com mais caracteres).
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);


        String maiorNome = "";
        int maiorQuantidade = 0;

        ArrayList<String> listasNomes = new ArrayList<>();
        for (int i = 1; i <= 5; i++){

            System.out.println("Digite o um nome");
            String nome01 = entrada.nextLine();
            listasNomes.add(nome01);
        }

        for (String listaNome : listasNomes) {
            if (listaNome.length() > maiorQuantidade) {
                maiorNome = listaNome;
                maiorQuantidade = listaNome.length();
            }
        }
        System.out.println("Maior quantidade: " + maiorQuantidade);
        System.out.println("Maior nome: " + maiorNome);

        }
    }

