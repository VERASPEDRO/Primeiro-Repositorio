package ExerciciosDia08;

import java.util.Locale;
import java.util.Scanner;

public class Ex11 {
    public static void main(String[] args) {
        //11.
        //Crie um programa que leia a hora do dia (0 a 23) e apresente “Bom dia”, “Boa tarde” ou
        //“Boa noite”.
        Scanner entrada = new Scanner(System.in);

        System.out.println("Infome a Hora Por Gentileza: ");
        String hora = (entrada.nextLine());
        String[] parte = hora.split(":");

        int horaNumero = Integer.parseInt(parte[0]);
        int horaMinutos = Integer.parseInt(parte[1]);


        if (horaNumero < 0 || horaNumero > 23 ||
                horaMinutos < 0 || horaMinutos   > 59) {

            if (horaNumero >= 0 && horaNumero <= 4.59) {
                System.out.println(hora + ": Horas Da Madrugada");
            } else if (horaNumero >= 5 && horaNumero <= 12) {
                System.out.println("Bom dia !");
            } else if (horaNumero >= 12 && horaNumero <= 17) {
                System.out.println("Boa tarde");

            } else if (horaNumero >= 18 && horaNumero <= 23) {
                System.out.println("Boa noite");
            } else {
                System.out.println("NUMERO INNCORRETO ");
            }
            entrada.close();
        }
    }
}