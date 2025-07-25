package Sorting;
public class BubbleSort {
    public static void main(String[] args){
        int[] arr= {2,1,4,6,5,3};
        boolean hasSwapped = true;
        while(hasSwapped){
            hasSwapped = false;
        for(int i=0;i<arr.length-1;i++){
           if(arr[i]>arr[i+1]){
               int temp= arr[i+1];
               arr[i+1]=arr[i];
               arr[i]=temp;
               hasSwapped=true;
           }
        }
        }
        for(int n:arr){
            System.out.print(n+" ");
        }
    }
}
