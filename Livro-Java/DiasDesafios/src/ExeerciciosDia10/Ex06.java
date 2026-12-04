package ExeerciciosDia10;

public class Ex06 {
    // 06.Sobrecarregue um método calcularMedia para funcionar com duas e com três notas.
    static double calcularMedia (double nota01, double nota02, double nota03) {
        return (nota01 + nota02 + nota03) / 3;
    }

    static double calcularMedia (double nota01, double nota02) {
        return (nota01 + nota02) / 2;
    }



}
