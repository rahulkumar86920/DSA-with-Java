package Conditional;

import java.util.Scanner;

public class DaysOfWeek {
    public static void main(String[] args) {
        // program to print the days of the week using the switch case 
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number from 1 to 7 to get the days name:");
        int day = sc.nextInt();

        switch (day) {
            case 1:
                System.out.println("Sunday");
                break;
            case 2:
                System.out.println("Monday");
                break;
            case 3:
                System.out.println("Tuesday");
                break;
            case 4:
                System.out.println("Wednesday");
                break;
            case 5:
                System.out.println("Thursday");
                break;
            case 6:
                System.out.println("Friday");
                break;
            case 7:
                System.out.println("Saturday");
                break;
        
            default:
                break;
        }
    }
}
