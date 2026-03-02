/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Metodo;

public class Metodo {
    public Metodo(){
    super();
    
    }
    
    public double Serie(int numero){
        // se o valor de entrada for igual a 1 entao ira retornar 1 para o caso base
     if (numero == 1)return 1;
     // Retorna  1/(função fatorial recursiva do numero atual) + função recursiva da serie do numero atual -1
     return 1.0/fatorial(numero) + Serie(numero-1);
    
    }
    
    //Função recursiva do fatorial
    public int fatorial(int num){
        //Caso numero for = 1, entao retorna 1 para caso base
    if(num == 1)return 1;
    // numero atual * funcao fatorial recursiva de numero atual - 1
    return num * fatorial(num - 1);
    }
    
}
