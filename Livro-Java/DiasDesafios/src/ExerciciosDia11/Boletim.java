package ExerciciosDia11;

import java.util.Scanner;

public class Boletim {
    static double calcularMedia (double nota1, double nota2){
        return (nota1 + nota2) / 2;
    }
    static String verificarSituacao (double media){
        if (media >= 7){
            return "APROCADO";
        }
        if (media >= 5){
            return "RECUPERACAO";
        }
        return "REPROVADO";
    }
    static  void apresentarResultado (String aluno, double media,String situacao) {
        System.out.println("=====================");
        System.out.println("Aluno:" + aluno);
        System.out.printf("Media: %.2f%n" + media);
        System.out.println("Situacão:" + situacao);
        System.out.println("======================");
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Nome do aluno:");
        String aluno = sc.nextLine();

        System.out.println("Primeira nota: ");
        double nota1 = Double.parseDouble(sc.nextLine());

        System.out.println("Segunda nota");
        double nota2 = Double.parseDouble(sc.nextLine());

        double media = calcularMedia(nota1, nota2);

        String situacao = verificarSituacao(media);

        apresentarResultado(aluno, media, situacao);

        sc.close();
    }


        }

