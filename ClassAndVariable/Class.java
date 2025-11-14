package ClassAndVariable;

import java.util.Scanner;

public class Class {
    public static void main(String args[]){
      //  System.out.println("Hello this is Rahul sah");

      // variable 
      /* int a = 10;
      int b = 20;
      System.out.println(a);
      System.out.println(b);

      String name = "Rahul Sah";

      System.out.println(name);

      a = 30;
      name="Preeti";
      System.out.println(a);
      System.out.println(name); */


      // taking input from the user
      Scanner sc = new Scanner(System.in);
    
      System.out.println("Enter your age :");
      int num1 = sc.nextInt();

      System.out.println("Enter Your Full Name :");
      String name = sc.next();

      System.out.println("Your name is :"+name);
      System.out.println("Your Entered  age is " + num1);


    }
}
