/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.manejodeerrores;

/**
 *
 * @author jhudi
 */
public class ManejoDeErrores {

    public static void main(String[] args) {
     int a =10; 
     int b=0;
     try{
         int resultado=a/b;
         System.out.println("Resultado: "+resultado);
         
     }catch(ArithmeticException e){
         System.out.println("Error: No se puede dividir entre cero");
        
     }
        
    }
}
