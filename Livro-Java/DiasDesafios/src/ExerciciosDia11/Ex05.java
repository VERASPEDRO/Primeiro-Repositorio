package ExerciciosDia11;

import java.util.Scanner;

public class Ex05 {
    public static void main(String[] args) {
        //05. Crie um programa que leia um CEP no formato 89000-000 e apresente apenas os
        //números.
        Scanner entrada = new Scanner(System.in);

        System.out.println("Informe o seu cep no formato 89000-000");
        String cep = entrada.nextLine();

        String cepSemIF =cep.replace("-", "");

        System.out.println("CEP Sem o hifen: " + cepSemIF);






    }
}
