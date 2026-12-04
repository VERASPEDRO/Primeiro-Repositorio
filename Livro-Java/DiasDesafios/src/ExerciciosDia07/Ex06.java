package ExerciciosDia07;

import java.util.Scanner;

public class Ex06 {
    public static void main(String[] args) {
        //6. Crie um programa que leia um usuário e uma senha e apresente true somente se forem
        //“admin” e “1234”.
        Scanner entrada = new Scanner(System.in);

        System.out.print("Digite o seu usuario: ");
        String usuario = entrada.nextLine();

        System.out.print("Digite a sua senha: ");
        int senha = entrada.nextInt();

        boolean usuarioCorreto = usuario.equals("admin");
        boolean senhaCorreta = senha == 1234;
        boolean usuarioPermitido = usuarioCorreto & senhaCorreta;

        System.out.println("acesso permitido " + usuarioPermitido);

        entrada.close();
    }
}
