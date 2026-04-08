/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.icetask620;

/**
 *
 * @author lab_services_student
 */
import java.util.*;

public class ICETASK620 {

    public static void main(String[] args) {
        
 Scanner input = new Scanner(System.in);
        
        int sum = 0;
        
        int number;
        System.out.println("Sum of Positive Numbers");
        
        System.out.println("Enter Positive Number");
        
        System.out.println("Enter Negative Number to stop");
        
        
         number = input.nextInt();
         
         while ( number >=0 ){
         sum = sum + number;
         System.out.println("Enter a number");
         
                  
                  number = input.nextInt();
                  
       if (number < 0){
           break;
    }
}
   System.out.println(" Total sum is = " + sum);
}
}

        
        
        
   