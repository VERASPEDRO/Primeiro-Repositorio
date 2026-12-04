package ExeerciciosDia10;

public class Ex11 {
    //Reescreva o exercício 6 da lição 8 (cálculo de imposto) transformando o cálculo em um
    //método.
    //06. Crie um programa que leia o salário de uma pessoa e calcule o imposto: isento até 2000,
    //10% até 5000 e 20% acima disso.
    static double calcularDeImposto (double salario) {
        if (salario <= 2000)
            return 0;
        else if (salario <= 5000){
            return salario * 0.10;
        }else {
            return salario * 0.20;

        }

    }

    public static void main(String[] args) {
        System.out.printf("O valor do seu imposto e: R$ %.2f%n" , calcularDeImposto(6000));
    }
}


