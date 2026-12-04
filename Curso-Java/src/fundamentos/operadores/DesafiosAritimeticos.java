package fundamentos.operadores;

public class DesafiosAritimeticos {
    public static void main(String[] args) {
        double numeA = Math.pow(6  * (3 + 2),2);
        double denA =  3 * 2 ;

        double numeB = (1-5) * (2-7);
        double denB = 2 ;
        double superiorA = numeA / denA;
        double superioB = Math.pow(numeB / denB,2);

        double superior = Math.pow(superiorA - superioB,3);
        double inferior = Math.pow(10,3);

        double resultado = superior/ inferior;

        System.out.println(resultado);




    }
}
