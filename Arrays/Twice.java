import java.util.HashSet;

public class Twice{

    // method to check if the element of the arrays appers twice in the array using the for loop
    public static boolean isTwice(int nums[]){
        for(int i=0;i<nums.length;i++){ // O(n^2)
            for(int j=i+1;j<nums.length;j++){
                if (nums[i] == nums[j]) {
                    return true;
                }
            }
        }
        return false;
    }
    // method to check if the element of the array appears twice in the arrray using the hashset
    public static boolean isTwiceHasg(int nums[]){
        HashSet<Integer> hash = new HashSet<>();  // O(n)

        for(int i=0;i<nums.length;i++){
            if (hash.contains(nums[i])) {
                return true;
            }
            hash.add(nums[i]);
        }
        return false;
    }
    public static void main(String args[]){
        int nums[] ={1,2,3,4,1};
       System.out.println(isTwiceHasg(nums));
    }
}