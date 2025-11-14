public class TrappedRainWater {
    public static int trappedWater(int arr[]) {
        int n = arr.length;

        //step 1 calculate left max boundary
        int leftmax[] = new int[n];
        leftmax[0] = arr[0];
        for (int i = 1; i < n; i++) {
            leftmax[i] = Math.max(arr[i], leftmax[i-1]);
        }

        //step 2 calculate right max boundary
        int rightmax[] = new int[n];
        rightmax[n - 1] = arr[n - 1];
        for (int j = n - 2; j >= 0; j--) {
            rightmax[j] = Math.max(arr[j], rightmax[j + 1]);
        }

        int trappedWaters = 0;
        for (int i = 0; i < n; i++) {
            int waterlevel = Math.min(leftmax[i], rightmax[i]);
            trappedWaters += waterlevel - arr[i];
        }
        return trappedWaters;
    }

    public static void main(String[] args) {
        int arr[] = { 4, 2, 0, 6, 3, 2, 5 };
        System.out.println(trappedWater(arr));
    }
}
