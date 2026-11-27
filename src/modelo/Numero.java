/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author User
 */
public class Numero {
    //Paso1 Definir atributos
    public int id;
    public double valor;
    public String tipo;
    public char signo;
    
//Creacion de metodos de logica de Negocio
    public void sumar(Numero n1, Numero n2){
        double suma=n1.valor+n2.valor;
        System.out.println("-------"+suma);
    }
    
    public double sumar(Numero n1){
        
        
        
        return this.valor+n1.valor;}
    
    
}
