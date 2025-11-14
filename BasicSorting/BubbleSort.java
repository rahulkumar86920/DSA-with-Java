package BasicSorting;

public class BubbleSort {
// method to calculate bubble sort
public static void bubbleSort(int arr[]){
    for(int turn=0;turn<=arr.length-1;turn++){
        for(int j=0;j<arr.length-1-turn;j++){

            if (arr[j] >arr[j+1]) {
                // swap
                int temp = arr[j];
                arr[j] = arr[j+1];
                arr[j+1] = temp;
            }
        }
    }
    // loop to print the array
    for(int k=0;k<arr.length;k++){
        System.out.print(arr[k] + " ");
    }
    //fir space
    System.out.println();
}
    public static void main(String[] args) {
         int arr[] = {5,1,2,4,3};

         bubbleSort(arr);
    }
}


// concept of the bubble sort is to push the largest element of the array at last position
