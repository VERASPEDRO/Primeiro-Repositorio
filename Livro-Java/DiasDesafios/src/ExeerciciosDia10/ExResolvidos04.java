package ExeerciciosDia10;

public class ExResolvidos04 {
    ///4) Crie um método maiorDeTres que receba três números e devolva o maior.
    static int maiorDeTres (int a, int b, int c){
        int maior = a;
        if (b > maior ){
            maior = b;
        }if (c > maior){
            maior = c;
        }
        return maior;
    }

    public static void main(String[] args) {
        System.out.println(maiorDeTres(10,40,52));
        System.out.println(maiorDeTres(70,58,102));
    }
}
