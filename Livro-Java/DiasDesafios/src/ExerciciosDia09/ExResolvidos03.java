package ExerciciosDia09;

import java.util.Scanner;

public class ExResolvidos03 {
    public static void main(String[] args) {
        //3) Crie um programa que leia a sigla de um estado e apresente o nome por extenso,
        //usando o switch como expressão.
        Scanner entrada = new Scanner(System.in);

        System.out.println("Digite a sigla do estado");
        String sigla = entrada.nextLine().strip().toUpperCase();

        String estado = switch (sigla){
            case "SC" -> "Santa Catarina";
            case "SP" -> "São Paulo";
            case "RJ" -> "Rio de Janeiro";
            case "MG" -> "Minas Gerais";
            case "RS" -> "Rio grande do sul";
            case "PR" -> "Parana";
            default -> "Estado não cadastrado";
        };
        System.out.println(estado);
        entrada.close();
    }
}
