package ExerciciosDia06;

import java.util.Scanner;

public class Ex10 {
    public static void main(String[] args) {


        //10. Crie um programa que leia quatro notas, acumule a soma com +=, conte as notas com ++
        //e apresente a média dividindo um pelo outro.
        double soma = 0;
        int contador = 0;
        Scanner usuario = new Scanner(System.in);
        System.out.print("Digite a primeira nota: ");
        double nota01 = Double.parseDouble(usuario.nextLine());
        System.out.print("Digite a segunda nota: ");
        double nota02 = Double.parseDouble(usuario.nextLine());
        System.out.print("Digite a terceira nota: ");
        double nota03 = Double.parseDouble(usuario.nextLine());
        System.out.print("Digite a quarta nota: ");
        double nota04 = Double.parseDouble(usuario.nextLine());

        soma += nota01;
        soma += nota02;
        soma += nota03;
        soma += nota04;

        contador ++;
        contador ++;
        contador ++;
        contador ++;

        System.out.println(" A soma das quatro notas e : " + soma);
        System.out.println(" A qtd de notas são " + contador + " Notas ");
        double media = (soma / contador);
        System.out.println("A media das quatro notas e " + media);

        
        usuario.close();


    }

}
