package ExeerciciosDia10;

import java.util.Scanner;

public class EX13Teste {
    static Scanner entrada = new Scanner(System.in);

    // 1. Método responsável por ler os dados
    static void lerDados() {

        System.out.print("Nome do aluno: ");
        String aluno = entrada.nextLine();

        System.out.print("Primeira nota: ");
        double nota01 = Double.parseDouble(entrada.nextLine());

        System.out.print("Segunda nota: ");
        double nota02 = Double.parseDouble(entrada.nextLine());

        System.out.print("Terceira nota: ");
        double nota03 = Double.parseDouble(entrada.nextLine());

        processarDados(aluno, nota01, nota02, nota03);
    }

    // 2. Método responsável por processar os dados
    static void processarDados(String aluno, double nota01,
                               double nota02, double nota03) {

        double media = (nota01 + nota02 + nota03) / 3;

        String situacao;

        if (media <= 5) {
            situacao = "REPROVADO";
        } else if (media <= 7) {
            situacao = "RECUPERAÇÃO";
        } else {
            situacao = "APROVADO";
        }

        apresentar(aluno, media, situacao);
    }

    // 3. Método responsável por apresentar os resultados
    static void apresentar(String aluno, double media, String situacao) {

        System.out.println("***********************");
        System.out.println("Aluno: " + aluno);
        System.out.printf("Média: %.2f%n", media);
        System.out.println("Situação: " + situacao);
        System.out.println("***********************");
    }

    public static void main(String[] args) {

        lerDados();
        // O método lerDados chama processarDados,
        // que chama apresentar.
}}
