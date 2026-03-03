/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Interfaceselambda.exercicio;

import java.util.Scanner;
import static petshop.Main.scanner;

/**
 *
 * @author Raquel Barros
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        var scanner = new Scanner(System.in);
        int option = -1;
        
        while (option >= 1 && option <=3) {
            System.out.println("Escolha a forma geometrica para calcular a area");
            System.out.println("1 - Quadrado");
            System.out.println("2 - Retangulo");
            System.out.println("3 - Circulo");
            System.out.println("4 - Sair do programa");
            switch(option){
                case 1 -> createSquare();
                case 2 -> createRectangle();
                case 3 -> createCircle();
                case 4 -> {
                    System.out.println("Saindo.....omg raquellllllll");
                    System.exit(0);
                }
                default -> {
                    break;
                }
            }

        }

        
    }
    private static GeometricForm createSquare(){
        System.out.println("Informe os tamanhos dos lados: ");
        var side = scanner.nextDouble();
        return new Square(side);
    }
    
     private static GeometricForm createRectangle(){
         System.out.println("Informe a altura e a base: ");
         var area = scanner.nextDouble();
         return new Rectangle(area);
     }
     
     private static GeometricForm createCircle() {
         System.out.println("Informe o raio do circulo: ");
         var radius = scanner.nextDouble();
         return new Circle(radius);
     }

}
