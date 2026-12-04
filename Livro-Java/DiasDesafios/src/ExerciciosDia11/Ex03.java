package ExerciciosDia11;
import java.util.Arrays;
import java.util.Scanner;

public class Ex03 {
    public static void main(String[] args) {
        //03. Crie um programa que leia um nome completo e apresente o último sobrenome.
        Scanner entrada = new Scanner(System.in);

        System.out.println("Informe o seu nome completo: ");
        String nome = entrada.nextLine().strip();

        String [] partes = nome.split(" ");

        System.out.println("Primeiro nome: " + partes[0]);
        System.out.println("Ultimo sobrenome: " + partes[partes.length-1]);
        entrada.close();
    }
}
