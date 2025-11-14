package BasicSorting;

public class BasicsSorting {
// linear search 
    public static void main(String[] args) {
        int target = 6;
        int arr[] = {1,2,1,4,5,3,5,6,4,3,7,2,6};
        for(int i=0;i<arr.length;i++){
          if (arr[i] == target) {
            System.out.println(arr[i] + " Element is found at:" + i + " postion");
            return;
          
          }
        }
    }
}