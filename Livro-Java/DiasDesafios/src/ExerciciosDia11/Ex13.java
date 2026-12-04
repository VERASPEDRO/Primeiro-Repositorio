package ExerciciosDia11;

import javax.print.DocFlavor;
import javax.swing.plaf.MenuBarUI;

public class Ex13 {
    //13. Crie um programa que apresente um cabeçalho de menu usando text block.
    public static void main(String[] args) {
        String menu =   """
                        **************************
                                Menu principal  
                        ***************************
                                  listar
                                  comprar
                                  cadastra
                        **************************** 
                                                    """;

        System.out.println(menu);
    }
}
