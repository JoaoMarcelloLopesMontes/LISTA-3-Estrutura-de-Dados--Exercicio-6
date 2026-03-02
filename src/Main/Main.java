/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Main;
import javax.swing.*;
import Metodo.Metodo;


public class Main {
   public static void main (String args[]){
   Metodo m = new Metodo();
   int numero = Integer.parseInt(JOptionPane.showInputDialog("Digite um numero para serie: "));
   double resultado = m.Serie(numero);
   System.out.println("O RESULTADO DA SERIE 1 + 1/2! + 1/3! ... ATÉ 1/N! É: " + resultado);
   } 
}
