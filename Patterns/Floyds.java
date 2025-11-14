package Patterns;

public class Floyds {
  public static void floys_with_number(int n) {
    int counter = 1;
    // outer loop to run the loop n time
    for (int i = 1; i <= n; i++) {
      // inner loop to print the counter
      for (int j = 1; j <= i; j++) {
        System.out.print(counter + " ");
        // update the counter after the one loop execution
        counter++;
      }
      System.out.println();
    }
  }

  public static void main(String args[]) {
    floys_with_number(5);
  }
}