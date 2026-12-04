package ExeerciciosDia10;

public class Ex07 {
    //07.Crie um método dobrar que receba um número e devolva o dobro, e chame-o três vezes
    //com valores diferentes.
    static double dobrar (double numero01){
        return ( numero01 * 2);
    }

    public static void main(String[] args) {
        System.out.println(dobrar(4));
        System.out.println(dobrar(5));
        System.out.println(dobrar(10));
    }
}

