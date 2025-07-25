package Generic_Java_Programs;

import java.util.Arrays;

public class MinimumDiff {
    public static void main(String[] args){
        int[] arr = {4,2,1,3};
        Arrays.sort(arr);
        int diff = arr[1] - arr[0];
        for(int i=1;i<arr.length-1;i++){
            int currentDiff = arr[i+1] - arr[i];
            System.out.println("[" + arr[i] + ", " + arr[i+1] + "]");
            if (currentDiff < diff) {
                diff = currentDiff;
            }
        }
    }
}
