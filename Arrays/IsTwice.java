import java.util.HashSet;

public class IsTwice {
        // both functions are fine but the difference is that the time complexity this programs will take n^2 time complexity which is worse 
        public static boolean isTwice(int arr[]){
            for(int i=0;i<arr.length;i++){
                for(int j=i+1;j<arr.length;j++){
                    if (arr[i]==arr[j]) {
                        return true;
                    }
                }
            }
            return false;
        }
        // this function will take o(n) time complexity which is good as compare to o(n^2)
        public static boolean isTwice2(int arr[]){
            
            HashSet<Integer> seen = new HashSet<>();
            for(int i=0;i<arr.length;i++){
                if (seen.contains(arr[i])) {
                    return true;
                } 
                seen.add(arr[i]);
            }
            return false;
        }
        public static void main(String[] args) {
            int arr[] = {1,2,3,4,5,6,7,9,1};

            System.out.println(isTwice2(arr));

        }
    }