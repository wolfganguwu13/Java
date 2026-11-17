/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package exerciciorepita;

import javax.swing.JOptionPane;

/**
 *
 * @author WolfGang
 */
public class ExercicioRepita {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        int n, s = 0, p = 0, i = 0, m = 0, c = 0, t = 0;
        do{
            n = Integer.parseInt(JOptionPane.showInputDialog(null, "Informe um numero(valor 0 interrompe): "));
            s += n;
            c++;
            if(n % 2 == 0){
                p++;
            } else{
                i++;
            }
            if(n > 100){
                m++;
            }         
        }while(n != 0);
        t = s / c;
        
        JOptionPane.showMessageDialog(null, "<html>Resultado final <hr>" + "<br>Somatorio vale: " + s + "<br>Total de pares: " + p + "<br>Total de impares: " + i + 
                "<br>Acima de 100: " + m + "<br>Media dos valores: " + t +"<html>");
    }
    
}
