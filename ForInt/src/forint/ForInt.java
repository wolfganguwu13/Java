/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package forint;

import java.util.Arrays;

/**
 *
 * @author WolfGang
 */
public class ForInt {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        int n[] = {3,5,1,8,4};
        Arrays.sort(n);
        for(int v: n){
            System.out.println(v);
        }
    }
    
}
