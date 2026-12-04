package ExeerciciosDia10;

public class Ex01 {
    //Crie um método calcularArea que receba base e altura e devolva a área de um
    //retângulo.
    static double calcularArea (double base, double altura){
      return base * altura;
    }

    public static void main(String[] args) {
        System.out.println(calcularArea(10,20));
    }
}