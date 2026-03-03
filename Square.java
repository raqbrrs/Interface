/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Record.java to edit this template
 */
package Interfaceselambda.exercicio;

/**
 *
 * @author Raquel Barros
 */
public record Square(double side) implements GeometricForm{

    @Override
    public double getArea() {
        return side * side; // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

}
