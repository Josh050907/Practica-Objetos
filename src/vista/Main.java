/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vista;

import javax.swing.JOptionPane;
import modelo.Numero;

/**
 *
 * @author User
 */
public class Main {
    
    public static void main(String[] args) {
        //Creacion de Objetos
        Numero n1 = new Numero();
        n1.id = 9;
        n1.signo = '+';
        n1.tipo = "Entero";
        n1.valor = 4;
        n1.valor=Double.parseDouble
        (JOptionPane.showInputDialog(null,"ingrese un número porfavor"));
        
        
        Numero n2 = new Numero();
        n2.valor = 9;
        n2.valor=Double.parseDouble
        (JOptionPane.showInputDialog(null,"ingrese un número porfavor"));
        
       // n1.sumar(n1, n2);
        
        System.out.println("*******" +n2.sumar(n1));
        
        
    }
}
