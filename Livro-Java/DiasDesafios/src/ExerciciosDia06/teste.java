package ExerciciosDia06;

public class teste {
    public static void main(String[] args) {
        int a = 5 ;
        int b = a ;
        int c = a + b ;

      //  c = c + b;  duas formas
          c += b ; /// c = c + b
          c -= b; ///  c = c - b
          c *= b; /// c = c * b
          c /= b; /// c = c / b

        System.out.println(c);
          c %= 2 ; // c = c % 2



        System.out.println(c);
    }
}
