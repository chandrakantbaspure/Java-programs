package Sorting;
public class SelectionSort {
    public static void main(String[] args){
        int[] nums = {2,0,2,1,1,0};
        int len = nums.length;
        int min_index;
        for(int i=0;i<len;i++){
            min_index=i;
            for(int j=i+1;j<len;j++){
                if(nums[j]<nums[min_index]){
                    min_index=j;
                }
            }
            int temp = nums[min_index];
            nums[min_index]=nums[i];
            nums[i]=temp;
        }

        for (int num : nums) {
            System.out.print(num + " ");
        }
    }
}
