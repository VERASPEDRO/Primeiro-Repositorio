package ExerciciosDia08;

import java.util.Locale;
import java.util.Scanner;


public class Tese {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner PV = new Scanner(System.in);

        System.out.print("Didite Uma Nota: ");
        double nota01 = Double.parseDouble(PV.nextLine());

        System.out.print("Didite Uma Nota: ");
        double nota02 = Double.parseDouble(PV.nextLine());

        double media = (nota01 + nota02) / 2;

        if (media >= 7) {
            System.out.println("Aluno Aprovado !" + media);
        }else if (media >= 5){
            System.out.println("Aluno em recuperação" + media);

            }else{
                System.out.println("REPROVADO");

            }

            PV.close();
        }
    }
