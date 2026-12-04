package ExerciciosDia13;

import java.util.Scanner;

public class ExResolvidos03 {
    //3) Crie um programa que peça uma senha até o usuário acertar.
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        String senha ;
        int tentataivas = 0;

        do {
            System.out.println("Digigte a senha:");
            senha = entrada.nextLine();
            tentataivas++;

            if (!senha.equals("1234")) {
                System.out.println("Senha incorreta.Tente novamente.");
            }
        }while (!senha.equals("1234"));

        System.out.println("Acesso liberada em " + tentataivas + "Tentativa(s).");

        entrada.close();


    }
}
