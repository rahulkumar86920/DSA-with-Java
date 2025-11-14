public class SubArrays {

  public static void SubAr(int arr[]) {
    int tp = 0;
    for (int i = 0; i < arr.length; i++) {

      int start = arr[i];
      for (int j = i; j < arr.length; j++) {
        int last = arr[j];
        for (int k = start; k < last; k++) {
          System.out.print(k);
          tp++;
        }
        System.out.println();
      }
      System.out.println();
    }
    System.out.println(tp);
  }

  public static void main(String[] args) {
    int arr[] = { 2, 3, 4, 5, 6 };
    SubAr(arr);
  }
}