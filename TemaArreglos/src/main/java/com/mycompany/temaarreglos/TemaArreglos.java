/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.temaarreglos;
import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;
/**
 *
 * @author PILARES
 */
public class TemaArreglos {
    
    //ARREGLO UNIDIMENSIONAL
    
    //Ejemplo 1

    public static void main(String[] args) {
      Scanner teclado= new Scanner(System.in) ;
      int []numeros = {7,5,6,7,9}; // Aqui entre corchetes se ponen los valores que se ocuparán en mi arreglo.
        System.out.println(numeros [3]);
        System.out.println(numeros [2]);
        System.out.println("En número en la segunda posicion es: "+numeros [1]);
        System.out.println(Arrays.toString(numeros));
        
        for (int x=0; x<=4; x++){
            System.out.println("numeros: "+numeros[x]);
        }
      //Ejemplo 2
      
      int []num_def=new int [5];//mi tamaño maximo es el 5
      num_def[0]=8;
      num_def[2]=64;
      num_def[4]=256;
      
      for (int y=0; y<5; y++){
          System.out.println("numeros definidos: "+num_def[y]);
      }
      
      //Ejemplo 3 asignacion del arreglo por teclado
      int []vector=new int[5];// La longitud de mi arreglo
      
      for (int i=0; i<vector.length; i++){
          System.out.println("Ingrese el valor del vector en la posición "+i);
          vector[i]=teclado.nextInt();
      }
        System.out.println("El arreglo es: ");
        System.out.println(Arrays.toString(vector));
        
        
       //Ejemplo 4, un vector dentro del vector
       int []a ={4,5,6};
       int [] b;
       b=a;
        System.out.println(a);//apunta a una dirección de  memoria
        System.out.println(b);//apunta a la misma direccion de memoria que a
        b[0]=99;
        System.out.println("a [0]: "+a[0]);
        
         //clonar "a" en "b" b=a.clone()
         b=a.clone();
         a [0]=33;
         System.out.println("Posisicion a[0]=:"+a[0]);
         System.out.println("Posicion b [0]=: "+b[0]);
        
         //Numeros Aleatorios
         Random r= new Random(); //Estamos eligiendo un numero aleatorio con esta funcion
         int x []=new int [100]; //le estamos creando un arreglo de 100 posiciones
         
         //ciclo for para rellenar el arreglo
         for (int i=0; i<x.length;i++){
             x[i]=r.nextInt(1000);//almacenamos para cada posicion de x[i] y toma un valor entre 0 y 1000
         }
         
         //imprimir el arreglo
         
         for (int j=0; j<x.length;j++){
             System.out.println("x["+(j+1)+"]:"+x[j]);
         }
         
        
      /*int vector[]= new int[10];
      
      //Asiganacion por teclado
      for(int i=0; i<vector.length;i++){
          System.out.println("Ingrese el valor del vector en la posición "+(i+1));
          vector[i]=teclado.nextInt();
      }
        System.out.println("El arreglo es: ");
        System.out.println(Arrays.toString(vector));
     int matriz[][]=new int [3][2];//primer corchete corresponde a las filas y el segundo a las columnas
     int f,c;
     
        for(f=0; f<3;f++){
         for(c=0;c<2;c++){
             System.out.println("Ingrese el valor de la posición f: "+ " c: "+c);
             matriz[f][c]=teclado.nextInt();
         }
     }
      //Impresion del arreglo
      for(int i=0; i<3;i++){
          for(int j=0;j<2;j++){
              System.out.println(matriz [i][j]+ "");
          }
          System.out.println();//Nueva linea después de cada fila.
      }*/
    }
  
}
