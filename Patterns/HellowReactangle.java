package Patterns;

public class HellowReactangle {
  // method to find out the hallow reactange pattern problem
  public static void hallow_Rectangle(int totRows, int totCols) {
    for (int i = 1; i <= totRows; i++) {
      for (int j = 1; j <= totCols; j++) {
        if (i == 1 || i == totRows || j == 1 || j == totCols) {
          // boundary cells
          System.out.print("*");
        } else {
          System.out.print(" ");
        }
      }
      System.out.println();
    }
  }
  public static void main(String[] args) {
    hallow_Rectangle(10, 7);
  }
}