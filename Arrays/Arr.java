public class Arr {

  // method for the linear search
  public static void linearSearch(int arr[], int num) {
    for (int i = 0; i < arr.length; i++) {
      if (num == arr[i]) {
        System.out.println("element " + arr[i] + " found at index " + i);
        break;
      }
    }
  }

  // method to print the largest in the array
  public static void largest(int arr[]) {
    int largest = 0;
    for (int i = 0; i < arr.length; i++) {
      if (arr[i] > largest) {
        largest = arr[i];
      }
    }
    System.out.println("the largest element of the array is : " + largest);
  }

  // method for the binary search algorithm in java
  public static int BinarySearch(int arr[], int searchKey) {
    int start = 0, last = arr.length - 1;
    int mid = ((start + last) / 2);

    while (start <= last) {
      if (arr[mid] == searchKey) {
        return mid;
      } else if (arr[mid] < searchKey) {
        // if search key is > arr[mid] then move to the right side of th program
        start = mid++;
      } else {
        last = mid--;
      }
    }
    return -1; //not found
  }

  //method for the reverse the arrays
  public static void Reverse(int arr[]) {

    int first = 0;
    int last = arr.length - 1;

    while (first < last) {
      int temp = arr[first];
      arr[first] = arr[last];
      arr[last] = temp;

      first++;
      last--;
    }
    for (int i = 0; i <= arr.length - 1; i++) {
      System.out.print(arr[i] + " ");
    }
  }

  // method to print the arr
  public static void printArr(int arr[]) {
    for (int i = 0; i <= arr.length; i++) {
      System.out.println(arr[i]);
    }
  }

  // method to print the print the pair of the array
  public static void printPair(int arr[]) {
    // outer loop
    int totalPair = 0;
    System.out.println("Following are the pair of array");
    for (int i = 0; i < arr.length - 1; i++) {
      // inner loop
      for (int j = i; j < arr.length - 1; j++) {
        System.out.print("(" + arr[i] + "," + arr[j + 1] + ")");
        totalPair++;
      }
      System.out.println();
    }
    System.out.println("Total Pair is : " + totalPair);
  }

  //method to print the subArrays
  public static void subArrays(int arr[]) {
    int totalSubArrays = 0;
  
    for (int i = 0; i < arr.length; i++) {

      for (int j = i; j < arr.length; j++) {
         int subArraysSum = 0;
        for (int k = i; k <= j; k++) {
          System.out.print(arr[k] + " ");
          subArraysSum+=arr[k];
        }
       
         totalSubArrays++;
       System.out.println();
        System.out.println("SubAryys sum is: "+subArraysSum);
        
      }
      System.out.println();
    }
    System.out.println("Total SubArrays :" + totalSubArrays);
  }

  public static void main(String args[]) {
    int arrs[] = { 2, 4, 6, 8, 10 };
   subArrays(arrs);
  }
}