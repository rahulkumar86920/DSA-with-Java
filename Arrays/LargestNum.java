public class LargestNum {
  // method to find out the largest number from the array
  public static int largest(int arr[]) {
    int largest = 0;

    for(int i=0;i<arr.length;i++){
      if (arr[i] >largest) {
        largest = arr[i];
      }
    }
    return largest;
  }

  public static void main(String[] args) {
    int nums[] = { 2, 4, 2, 5, 7, 3, 46, 81 };

    System.out.println(largest(nums));

  }
}