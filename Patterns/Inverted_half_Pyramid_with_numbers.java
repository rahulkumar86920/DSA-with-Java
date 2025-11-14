package Patterns;

public class Inverted_half_Pyramid_with_numbers {
  // method to find out the inverted half pyramid
  public static void Inverted_half_Pyramid_with_num(int n) {
    // outer loop for the number of rows(n)
    for (int i = 1; i <= n; i++) {
      // inner loop to print the j
      for (int j = 1; j <= n - i + 1; j++) {
        System.out.print(j);
      }
      System.out.println();
    }
  }

  public static void main(String[] args) {
    Inverted_half_Pyramid_with_num(5);
  }
}