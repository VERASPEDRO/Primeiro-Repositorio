package ExeerciciosDia10;

import java.util.Scanner;

public class Boletim {
    static double calcularMedia(double nota1, double nota2) {
        return (nota1 + nota2) / 2;
    }

    static String verificarSituacao(double media) {
        if (media >= 7) {
            return "APROVADO";
        }
        if (media >= 5) {
            return "RECUPERAÇÃO";
        }
        return "REPROVADO";
    }

    static void apresentarResultado(String aluno, double media, String situacao) { //3
        System.out.println("========================");
        System.out.println("Aluno: " + aluno);
        System.out.printf("Aluno: %.2f%n", media);
        System.out.println("Situação: " + situacao);
        System.out.println("=========================");
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Nome do aluno ");
        String aluno = scanner.nextLine();

        System.out.println("Primeira nota: ");
        double nota1 = Double.parseDouble(scanner.nextLine());

        System.out.println("Segunda nota: ");
        double nota2 = Double.parseDouble(scanner.nextLine());

        double media = calcularMedia(nota1, nota2);

        String situacao = verificarSituacao(media);

        apresentarResultado(aluno, media, situacao);

        scanner.close();
    }
}