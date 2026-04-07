/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.seleccion_peliculas;
import java.util.Scanner;
/**
 *
 * @author PILARES
 */
public class Seleccion_Peliculas {

    public static void main(String[] args) {
        System.out.println("Bienveido");
        System.out.println("Selecciona la pelicula que quieres ver");
        System.out.println("1.-Jurassic Park");
        System.out.println("2.-A ciegas");
        System.out.println("3.-Lord of the Rings");
        System.out.println("4.-Titanic");
       
        //Declarar variables
        
        Scanner teclado= new Scanner(System.in);
        int num_peli= teclado.nextInt();
        
        //Lógica del switch
        
        switch(num_peli){
            case 1: 
                System.out.println("La pelicula que seleccionaste es Jurassic Park");
                break;
            case 2: 
                System.out.println("La pelicula que seleccionaste es A Ciegas");
                break;
            case 3: 
                System.out.println("La pelicula que seleccionaste es The Lord of the Rings");
                break;
            case 4: 
                System.out.println("La pelicula que seleccionaste es Titanic");
                break;
            default: System.out.println("No se encuentra esa pelicula");
            
        }
        
        
    }
}
