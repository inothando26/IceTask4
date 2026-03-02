/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.icetask4;

/**
 *
 * @author lab_services_student
 */
public class IceTask4 { 
    
    public static void ShowCollege(){
        System.out.println("The college name is Emeris Sandton");
    }
    public static void CalculateSum(int num1,int num2){
        int Sum = num1 + num2;
        System.out.println(Sum);
    }
    public static int multiplyNumbers(int a, int b) {
        return a * b;
    }

    public static void main(String[] args) {
        int num1 = 5;
        int num2 = 4;
        ShowCollege();
        CalculateSum(num1,num2);
        int multiply = multiplyNumbers(num1,num2);
        System.out.println(multiply);
        
        
       
            
        
    }
}
