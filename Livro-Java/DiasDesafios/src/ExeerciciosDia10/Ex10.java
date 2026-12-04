package ExeerciciosDia10;

public class Ex10 {
 //10.Crie um método menorDeTres que receba três números e devolva o menor.
    static double menorDeTres (double numero01, double numero02, double numero03){
        if (numero01 <= numero02 && numero01 < numero03){
            return numero01;
        }
        if (numero02 <= numero01 && numero02 < numero03){
            return numero02;
        }else {
            return numero03;
        }
    }

    public static void main(String[] args) {
        System.out.println(menorDeTres(10,40,2));
    }
    }

