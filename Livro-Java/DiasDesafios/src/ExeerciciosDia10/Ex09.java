package ExeerciciosDia10;

public class Ex09 {
    // 09. Crie um método calcularSalarioLiquido que receba o salário bruto e o percentual
    //de desconto e devolva o líquido.
    static  double calcularSalarioLiquido (double salarioBruto, double percentualDesconto ){
        return (salarioBruto * (percentualDesconto  /100));
    }

    public static void main(String[] args) {
        System.out.println(calcularSalarioLiquido(3000, 10));
    }
    }