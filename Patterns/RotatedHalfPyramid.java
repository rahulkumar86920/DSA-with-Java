package Patterns;

public class RotatedHalfPyramid {
  // method to find out the rotated half pyramid
  public static void rotated(int row) {
    // outer loop
    for (int i = 1; i <= row; i++) {
      // print space
      for (int j = 1; j <= row - i; j++) {
        System.out.print(" ");
      }
      // print stars
      for (int k = 1; k <= i; k++) {
        System.out.print("*");
      }
      System.out.println();
    }
  }

  public static void main(String[] args) {
    rotated(5);
  }
}