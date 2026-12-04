package ExerciciosDia11;

import java.util.Scanner;

public class manipulacaoTexto {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.println("Digite o seu nome completo: ");
        String nomeCompleto = entrada.nextLine().strip();

        System.out.println("Maisculas: " + nomeCompleto.toUpperCase() );
        System.out.println("Minusculas: " + nomeCompleto);
        System.out.println("Quantidade de caracteres: " + nomeCompleto.length());
        System.out.println("primeira letra: " + nomeCompleto.charAt(0));

        String [] partes = nomeCompleto.split(" ");

        String primerioNome = partes[0];

        String ultimoSobrenome = partes[partes.length -1 ];

        System.out.println("Primeiro nome: " + primerioNome);
        System.out.println("Ultimo sobrenome: " + ultimoSobrenome);
        System.out.println("Quantidade de palavras: " + partes.length);

        System.out.printf("Olá %s, seja bem-vindo !%n", primerioNome);

        entrada.close();
    }
}
