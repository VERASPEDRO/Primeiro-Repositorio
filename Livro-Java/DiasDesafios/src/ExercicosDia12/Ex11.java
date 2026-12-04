package ExercicosDia12;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Ex11 {
    //11.Crie uma lista de notas, calcule a média e apresente quantas notas estão acima dela.
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        List<Double> notas = new ArrayList<>();
        List<String> nomes = new ArrayList<>();
        System.out.println("Informe o nome dos 4 Alunos: ");
        for (int i = 0; i < 4 ; i ++){
            nomes.add(entrada.nextLine());
        }
        System.out.println("Informe as notas dos 4 Alunos: ");
        for (int i = 0; i < 4 ; i ++){
            notas.add(entrada.nextDouble());
        }
        double soma = 0;
            for (Double nota : notas){
                soma += nota;
        }
        double media = soma / notas.size();

            int acimaMedia = 0;

        for (int i = 0; i < notas.size() ;  i ++){

            if (notas.get(i) > media) {
                System.out.println(nomes.get(i) + " - " + notas.get(i));
                acimaMedia++;
            }
            }
                System.out.printf("Média da turma: %.2f%n", media);
                System.out.println("Alunos acima da média: " + acimaMedia);
            }

    }

