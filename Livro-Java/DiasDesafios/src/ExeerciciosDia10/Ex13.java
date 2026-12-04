package ExeerciciosDia10;

import javax.management.MBeanAttributeInfo;
import java.util.Scanner;


import java.util.Scanner;

public class Ex13 {

    static Scanner entrada = new Scanner(System.in);

    // 1. Lê os dados
    static double[] lerDados() {
        double[] notas = new double[3];

        System.out.println("Digite a primeira nota:");
        notas[0] = entrada.nextDouble();

        System.out.println("Digite a segunda nota:");
        notas[1] = entrada.nextDouble();

        System.out.println("Digite a terceira nota:");
        notas[2] = entrada.nextDouble();

        return notas;
    }

    // 2. Processa os dados
    static String processarDados(double[] notas) {
        double media = (notas[0] + notas[1] + notas[2]) / 3;

        if (media <= 5) {
            return "REPROVADO";
        } else if (media <= 7) {
            return "RECUPERAÇÃO";
        } else {
            return "APROVADO";
        }
    }

    // 3. Apresenta os dados
    static void apresentar(String resultado) {
        System.out.println("Situação do aluno: " + resultado);
    }

    public static void main(String[] args) {
        double[] notas = lerDados();
        String resultado = processarDados(notas);
        apresentar(resultado);
    }
}
