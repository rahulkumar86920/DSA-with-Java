import java.util.Scanner;

public class SecundLargest {

  public static void main(String args[]) {
    Scanner sc = new Scanner(System.in);
    // taking input for the size of the arrays
    System.out.println("Enter the size of the Array :");
    int n = sc.nextInt();
    int arr[] = new int[n];

    // taking input for the element of the array
    for (int i = 0; i < arr.length; i++) {
      System.out.println("Enetr the " + i + "th Element id of the Array");
      arr[i] = sc.nextInt();
    }

    int largest = 0;
    int seclarg = 0;
    // next step to find out the 2nd largest element of the array
    for (int i = 0; i <arr.length; i++) {
      if (arr[i] > largest) {
        largest = arr[i];
      }
      // secund largets element 
      if (arr[i] < largest) {
        seclarg = arr[i];
      }
    }
    System.out.println("largest element is : " + largest);
    System.out.println("2nd largest element is : " + seclarg);
  }
}

// this question currently not abled to solved,next time will solve for sure
// solve