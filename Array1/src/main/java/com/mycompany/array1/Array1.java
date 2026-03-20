/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.array1;
import java.util.Scanner;
/**
 *
 * @author acost
 */
public class Array1 {

    public static void main(String[] args) {
        Scanner teclado = new Scanner (System.in);
        
        int x[] = {1,3,10,11};
        
        int z;
        
        for(z=0; z<4; z++){
        System.out.println("Posicion" + z + "Contiene" + x[z] );
        }
    }
}
