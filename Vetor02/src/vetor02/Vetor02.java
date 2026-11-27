/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package vetor02;

import java.util.Arrays;
/**
 *
 * @author WolfGang
 */
public class Vetor02 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        int v[] = {3,7,6,1,9,4,2};
        for(int vet: v){
            System.out.println(vet);
        }
        System.out.println("");
        int p = Arrays.binarySearch(v, 1);
        System.out.println("Encontrei o valor na posicao " + p);
        
    }
    
}
