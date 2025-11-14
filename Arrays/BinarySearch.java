public class BinarySearch {

  // method to find out the target elemeent using the binary search
  public static int binart(int arr[], int target) {
    int start = 0;
    int last = arr.length - 1;

    for (int i = 0; i < arr.length; i++) {
      int mid = (start + last) / 2;

      // mid condition
      if (arr[mid] == target) {
        return mid;
      }
      if (arr[mid] > target) {
        // move left side
        last = mid - 1;
      } else {
        // move right
        start = mid + 1;
      }
    }
    return -1;
  }

  public static void main(String[] args) {
    int arr[] = { 2, 2, 4, 6, 7, 8, 9, 12, 15, 17 };
    int target = 178;
    System.out.println(binart(arr, target));
  }
}