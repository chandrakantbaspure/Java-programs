package Sorting;
public class HeightChecker {
    public static void main(String[] args){
        int[] arr = {1,2,3,4,5};
       System.out.println( heightChecker(arr));

    }
    public static int heightChecker(int[] heights){
        int j=0;
        int[] expected= new int[heights.length];
        for(int num:heights){
            expected[j++]=num;
        }
        boolean hasSwapped = true;
        while(hasSwapped){
            hasSwapped = false;
            for( int i=0;i<heights.length-1;i++){
                if(heights[i]>heights[i+1]){
                    int temp= heights[i+1];
                    heights[i+1]=heights[i];
                    heights[i]=temp;
                    hasSwapped=true;
                }
            }
        }
        int notMatched=0;
        for(int i = 0; i<heights.length; i++){
                if(heights[i]!=expected[i]){
                    notMatched++;
                }
            }
       return notMatched;
    }
}
