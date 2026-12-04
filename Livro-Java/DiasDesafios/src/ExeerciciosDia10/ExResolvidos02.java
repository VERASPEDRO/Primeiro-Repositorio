package ExeerciciosDia10;
///2) Crie um método ehPar que receba um inteiro e devolva true ou false.

public class ExResolvidos02 {
    static boolean ehpar (int numero){
        return numero % 2 == 0;

    }
    public static void main(String[] args) {
        System.out.println(ehpar(10));
        System.out.println(ehpar(7));
    }
}
