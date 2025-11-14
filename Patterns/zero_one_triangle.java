package Patterns;

public class zero_one_triangle {

  // method to find out the 0 1 trinagle
  public static void zeroOneTriangle(int n) {
    // outer loop to run the n time loops
    for (int i = 1; i <= n; i++) {
      // inner loop to run the i time loop
      for (int j = 1; j <= i; j++) {

        if ((i + j) % 2 == 0) {// even
          System.out.print(" 1 ");
        } else {
          System.out.print(" 0 ");
        }
      }
      System.out.println();
    }
  }

  public static void main(String args[]) {
    zeroOneTriangle(6);

  }
}