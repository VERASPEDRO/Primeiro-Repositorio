package ExerciciosDia08;

import java.util.Scanner;

public class Ex03RESO {
    public static void main(String[] args) {
        //3) Crie um programa que leia um usuário e uma senha e apresente “Acesso liberado”
        //se forem “admin” e “1234”
        Scanner entrada = new Scanner(System.in);

        System.out.println("Digite um nome de usuario: ");
        String usuario = entrada.nextLine();

        System.out.println("Digite uma senha");
        String senha = entrada.nextLine();

        if (usuario.equals("admin") && senha.equals("1234")) {
            System.out.println("acesso liberado");
        }else {
            System.out.println("Usuario ou senha invalidos");
        }
         entrada.close();
        }
    }
