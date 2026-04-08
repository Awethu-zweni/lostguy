/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.calculator;

/**
 *
 * @author Student
 */

import java.util.Scanner;
public class Calculator {

    public static void main(String[] args) {
        //varible declaration
        int x;
        int y;
        int sum;
        int diff;
        int mult;
        int div;
        //Input
        Scanner sc = new Scanner(System.in);//create an object that reads user input from the keyboard.
        System.out.println("Enter the first number: ");
        x = sc.nextInt();//read an integer from the user and store it in the variable x.
        System.out.println("Enter the first number: ");
        y = sc.nextInt();
        //Call to sum method
        sum = sum(x, y);
        diff = diff(x, y);
        mult = mult(x, y);
        
        //Output
        System.out.println("The sum of two numbers x and y is : "+sum);
        System.out.println("The difference of two numbers x and y is : "+diff);
        System.out.println("The multiplication of two numbers x and y is : "+mult);
        if(y==0){
            System.out.println("Division by zero is not allowed");}
        else
        {
          div = div(x, y);  
          System.out.println("The division of two numbers x and y is : "+div);
        }
        }
    //method that calculates the sum
    public static int sum(int a, int b) {
        int sum = a + b;
        return sum; }
    public static int diff(int r, int o) {
        int diff = r - o;
        return diff; }
    public static int mult(int f, int h) {
        int mult = f * h;
        return mult; }
    public static int div(int c, int n)  {
        int div = c / n;
        return div;  } 
    }