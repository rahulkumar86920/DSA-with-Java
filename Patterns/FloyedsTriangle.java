package Patterns;

public class FloyedsTriangle {
  // method to find out the floyeds triangle
  public static void triangle(int n) {
    for (int i = 1; i <= n; i++) {
      for (int j = i; j <= n; j++) {
        System.out.print(j);
      }
      System.out.println();
    }
  }
  public static void main(String[] args) {
    triangle(5);
  }
}