/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.calculatordemo;

/**
 *
 * @author Student
 */
import javax.swing.JOptionPane;

public class CalculatorDemo 
{

    public static void main(String[] args) 
    {
      //variables declaration
        String firstnumber, secondnumber;
        double num1, num2, sum, diff, mult, div;
        
                
        firstnumber = JOptionPane.showInputDialog(null,
                "Enter first number", "imput first number",
                JOptionPane.INFORMATION_MESSAGE);
        num1 = Double.parseDouble(firstnumber);
        
        secondnumber = JOptionPane.showInputDialog(null,
                "Enter second number","input Second Number", 
                JOptionPane.INFORMATION_MESSAGE);
        num2 = Double.parseDouble(secondnumber); 
        sum = num1 + num2;
        diff = num1 - num2;
        mult = num1*num2;
        div = num1/num2;
        JOptionPane.showMessageDialog(null,
                "The sum of the tow numbers is: " + sum);
        JOptionPane.showMessageDialog(null,
                "The difference of the tow numbers is: " + diff);
         JOptionPane.showMessageDialog(null,
                "The multiplication of the tow numbers is: " + mult);
          JOptionPane.showMessageDialog(null,
                "The division of the tow numbers is: " + div);
        JOptionPane.showMessageDialog(null,
                "Done");
    }
}
