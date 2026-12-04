import java.util.Scanner;

public class Comparacoes {
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        System.out.println("Digite o nome do aluno: ");
        String aluno = entrada.nextLine();

        System.out.println("Digite a primeira nota: ");
        double nota1 = Double.parseDouble(entrada.nextLine());

        System.out.println("Digite a segunda nota: ");
        double nota2 = Double.parseDouble(entrada.nextLine());

        double media = (nota1 + nota2) / 2;
        System.out.printf("Media de %s: %.2f%n", aluno , media);

        if (media >= 7) {
            System.out.println("situação: APROVADO");

        }else if (media>=5) {
            System.out.println("situação: RECUPERAÇÃO");

            double pontosFalatando = -media;
            System.out.printf("Faltaram %.2f pontos. %n",
                    pontosFalatando);
        }else{
            System.out.println("situação: REPROVADO");


        }

entrada.close();
    }
}
