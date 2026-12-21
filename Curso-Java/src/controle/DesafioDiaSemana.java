package controle;

import java.util.Scanner;

public class DesafioDiaSemana {

        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            System.out.println("Digite os nome dos dias das semanas");
            String dia = sc.nextLine();

            if (dia.equalsIgnoreCase("segunda")){
                System.out.println(1);
            } else if (dia.equalsIgnoreCase("terça")) {
                System.out.println(2);
            } else if (dia.equalsIgnoreCase("quarta")) {
                System.out.println(3);
            }else if ("quinta".equalsIgnoreCase(dia))
                System.out.println(5);

        }

    }


