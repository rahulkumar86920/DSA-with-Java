package Loops;

import java.util.Scanner;

public class BasicsLoops {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // print the number from 1 to 100
       /*  int num = 100;
        for(int i=1;i<=num;i++){
            System.out.println(i);
        } */

        // program to sum the first natural number
        /* System.out.println("Enter a number to get the sum of first natural numbers :");
        int n = sc.nextInt();
        int sum =0;
        int counter =0;
        while (counter <=n) {
            sum +=counter;
            counter++;
        }
        System.out.println("Sum of first natural number is : "+ sum); */

        // program to print the square pattern 

       /*  for(int i=1;i<=4;i++){
            System.out.println("* * * * *");
        } */    
/* 
        int num = 16022002;

        while (num > 0) {
            int last_digit = num%10;
            System.out.print(last_digit +" ");
            num/=10;

        } */


        // rogram to check skip the module of  10 
        
       /*  do {
            System.out.println("Enter a number :");
            int num = sc.nextInt();
            if (num %10 ==0) {
                continue;
            }
            System.out.println("Yor number was " + num);
            
        } while (true); */

        // program to check if the number is given by the user is prime number or not 
       /*  System.out.println("Enter a number to chekc if it is a prime  numer or not");
        int num = sc.nextInt();

        boolean isPrime = true;
        for(int i=2;i<=Math.sqrt(num);i++){
            if (num % i==0) {
                isPrime = false;
            }
        }
        if (isPrime == true) {
            System.out.println("Entered Number is Prime: ");
        }else{
            System.out.println("Entered number is not prime:");
        } */


        // program to print the sum  od the even and odd numnber
        int evemsum =0, oddsum = 0;

        System.out.println("Enter the number of Integer :");
        int n=  sc.nextInt();
        System.out.println("Enter the "+ n + " Enterger:");
        for(int i=0;i<n;i++){
            int num = sc.nextInt();
            if (num%2 == 0) {
                evemsum+=num;
            }else{
                oddsum+=num;
            }
        }

        System.out.println("The evem sum is "+ evemsum);
        System.out.println("The odd sum is "+ oddsum);
    }
}
