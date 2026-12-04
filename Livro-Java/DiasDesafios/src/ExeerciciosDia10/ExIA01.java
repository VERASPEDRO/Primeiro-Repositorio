package ExeerciciosDia10;

import java.util.Scanner;

public class ExIA01 {

  static Scanner entrada = new Scanner(System.in);

  static void lerDados (){

      System.out.println("Nome funcionario: ");
      String nome = entrada.nextLine();

      System.out.println("Salario funcionario: ");
      double salario = Double.parseDouble(entrada.nextLine());

      System.out.println("Percentual Bonus");
      double bonus = Double.parseDouble(entrada.nextLine());

    }
    public static void main(String[] args) {
        lerDados();

    }
    static double processarDados (double salario,double percentual){
      double valorBonus = salario * (percentual / 100);
      return salario + valorBonus;

    }

}
