public class Linear {
  //this method is to find out the key element of the array using the linear search
  public static int LinerSearch(int arr[], int key) {
    for (int i = 0; i <= arr.length - 1; i++) {
      if (arr[i] == key) {
        return i;
      }
    }
    return -1;
  }

  public static void main(String[] args) {
    int nums[] = { 2, 3, 4, 2, 5, 6, 36, 73 };
    int key = 73;
    System.out.println(LinerSearch(nums, key));
  }
}