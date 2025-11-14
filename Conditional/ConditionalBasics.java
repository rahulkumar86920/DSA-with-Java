package Conditional;

import java.util.Scanner;

public class ConditionalBasics {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        /*
         * int a = 10;
         * int b = 20;
         * if(a>b){
         * System.out.println("a is greater than b ");
         * }else{
         * System.out.println("b is greater than a ");
         * }
         */
        /*
         * System.out.println("Enter your age: ");
         * int age = sc.nextInt();
         * 
         * if (age >= 18) {
         * System.out.println("your enter age is :"+ age);
         * System.out.println("Your are adult you can drive and and vote:)");
         * }else{
         * System.out.
         * println("you are not adult , you cannot drive and vote wait for the right time "
         * );
         * }
         */

        // print the largest value from tho numbers
        /*
         * int x =10;
         * int y = 91;
         * 
         * if (x>y) {
         * System.out.println("largest value is :" + x);
         * }else{
         * System.out.println("largest number is :" + y);
         * }
         */

        // checking if the number id even or odd
        /*
         * int num = 110;
         * 
         * if (num %2 ==0) {
         * System.out.println("Number is Even");
         * }
         * else{
         * System.out.println("Number is Odd");
         * }
         */

        // else if concept

        /*
         * System.out.println("Enter your age :");
         * int age = sc.nextInt();
         * if (age >= 18) {
         * System.out.println("ADULT");
         * }
         * else if (age >= 13 && age < 18){
         * System.out.println("TEENAGER");
         * }
         * else{
         * System.out.println("CHILD");
         * }
         */


        // program to calculate the tax on income
        /*
         * System.out.println("Enter you Income :)");
         * double income = sc.nextDouble();
         * double tax;
         * 
         * if (income < 500000) {
         * System.out.println("your income is below 5 lakhs so no tax you have to pay");
         * }
         * else if(income>=500000 && income < 1000000){
         * tax = 0.20 *income;
         * System.out.println("you have to pay the :"+tax + " On your income");
         * }
         * else{
         * tax = 0.30 *income;
         * System.out.println("your income is greater than 1000000 so you have to pay:"
         * + tax + "on your income");
         * }
         */


        // program to check largest value from 3 numbers
        /*
         * int a = 100;
         * int b = 200;
         * int c = 300;
         * // here first im checking if the number a is greater than b and c
         * if (a>b && a>c) {
         * System.out.println(a);
         * // here im checking if the number b is greater than c
         * }else if (b>c) {
         * System.out.println(b);
         * }
         * // else if none a and b is not greater then c will get print
         * else{
         * System.out.println(c);
         * }
         */

        // using the ternary operrator
       /*  int number = 19;
        String type = ((number % 2) == 0) ? "Even" : "ODD";
        System.out.println(type); */

        

    }
}
