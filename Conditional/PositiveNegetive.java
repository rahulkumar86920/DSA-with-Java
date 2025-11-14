package Conditional;

import java.util.Scanner;

public class PositiveNegetive {
    public static void main(String[] args) {
        //program to check if the number is positive or negetive
       /*  Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number :");
        double number = sc.nextDouble();

        if (number >0) {
            System.out.println("number is positive");
        }
        else{
            System.out.println("number is negetive");
        } */

        // smal program for the ternary opertaor
        int a=63,b=36;
        boolean x = (a<b)?true:false;
        int y= (a>b)?a:b;
        System.out.println(x);
        System.out.println(y);
    }
}
