/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.arreglobidimensional;

/**
 *
 * @author PILARES
 */
public class ArregloBidimensional {

    public static void main(String[] args) {
        //Asignar valores
        int matriz [][]=new int [4][4];
        int contador = 1;
        for (int i =0; i <4;i++){
            for (int j =0; j <4; j ++){
                 matriz [i][j] = contador++;  
            }        
        }
        //Imprimir la matriz
        for (int i=0; i<4;i++ ){
            for (int j =0; j <4; j ++){
                System.out.print(matriz[i][j]+"\t");
            }
            System.out.println();
        }
}
}
