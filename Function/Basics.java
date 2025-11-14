package Function;

import java.util.Scanner;

public class Basics {
  // method to return the sum of two numbers
  static int cal(int a, int b) {
    return a + b;
  }

  // program for the factorial
  public static int fact(int n) {
    int facto = 1;
    for (int i = 1; i <= n; i++) {
      facto = facto * i;
    }
    return facto;
  }

  // program for the binominal coeffiecient
  public static int binCoeff(int n, int r) {
    int fact_n = fact(n);
    int facto_r = fact(r);
    int fact_nmr = fact(n - r);

    int biCoe = fact_n / (facto_r * fact_nmr);
    return biCoe;
  }

  // program to check if the number is prime or not
  public static boolean isPrime(int n) {
    boolean isPrime = true;
    for (int i = 2; i <= n - 1; i++) {
      if (n % i == 0) {
        isPrime = false;
        break;
      }
    }
    return isPrime;
  }

  // program to print the prime numbers in a range
  public static void prineInRange(int n) {
    for (int i = 2; i <= n - 1; i++) {
      if (isPrime(i) == true) {
        System.out.print(i + " ");
      }
    }
  }

  // program for the average of the three numbers
  public static int threeAverage(int x, int y, int z) {
    return (x + y + z) / 3;
  }

  // method to find out the entered number is even or odd
  public static boolean isEven(int num) {

    if (num % 2 == 0) {
      return true;
    }
    return false;
  }

  public static int sum(int a, int b) {
    int sum = a + b;
    return sum;
  }

  // function to swap the valiable
  public static void swap(int a, int b) {
    int temp = a;
    a = b;
    b = temp;
    System.out.println("a = " + a);
    System.out.println("b = " + b);
  }

  public static int products(int a, int b) {
    int prd = a * b;
    return prd;
  }

  // method to findout the factorial of a number
  public static int facto(int n) {
    int factorial = 1;
    for (int i = 1; i <= n; i++) {
      factorial = factorial * i;

    }
    return factorial;
  }

  // program to check for primenumber
  public static boolean isPrimeOptimized(int n) {
    boolean isPrime = true;
    if (n == 2) {
      return true;

    }

    for (int i = 2; i <= Math.sqrt(n); i++) {
      if (n % 2 == 0) {
        isPrime = false;
      }
    }
    return isPrime;
  }

  // method to print the isprime in a range
  public static void PrimeInRange(int n) {
    int primeCount = 0;
    for (int i = 1; i <= n; i++) {
      if (isPrimeOptimized(i) == true) {
        System.out.println(i + " this is prime number:)");
        primeCount++;
      }
    }
    System.out.println(primeCount + " prime number is available in the range you enterd ");
  }

  // method to findout the if the number is entered is even or odd
  public static void isEven() {
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter a Interger :");
    int num = sc.nextInt();

    if (num % 2 == 0) {
      System.out.println("number :" + num + " is Even number ");
    } else {
      System.out.println("number : " + num + " is Odd number ");
    }
  }

  // method to findout the sum of digit integer
  public static int sumOfDigit(int n) {
    int sum = 0;
    while (n > 0) {
      int lastDigit = n % 10;
      sum += lastDigit;
      n /= 10;
    }
    return sum;
  }

  public static void main(String args[]) {
    Scanner sc = new Scanner(System.in);
    int a = 4;
    int b = 20;
    System.out.println(sumOfDigit(485));

  }
}
