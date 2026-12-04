package ExerciciosDia11;

import java.util.Scanner;

public class Ex07 {
    public static void main(String[] args) {
        // 07.Crie um programa que leia uma data no formato 04/08/2026 e apresente dia, mês e
        //ano em linhas separadas.

        Scanner entrada = new Scanner(System.in);

        System.out.println("Informe a sua data de nascimento: ");
        String data = entrada.nextLine();

        String [] partes = data.split("/");

        String dia = partes[0];
        String mes = partes[1];
        String ano = partes[2];

        System.out.println("Dia: " + dia);
        System.out.println("Mes: " + mes);
        System.out.println("Ano: "+ ano);


        entrada.close();
    }
}
