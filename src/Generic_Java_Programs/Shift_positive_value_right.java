package Generic_Java_Programs;

public class Shift_positive_value_right {
    public static void main(String[] args) {

        int[] arr = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, -1, -2, -3, -4, -5, -6, -7, -8, -9, -10};
       for(int i = 0; i < arr.length; i++) {
           if (arr[i] > 0) {
               for (int j = i + 1; j < arr.length; j++) {
                   if (arr[j] < 0) {
                       int temp = arr[i];
                       arr[i] = arr[j];
                       arr[j] = temp;
                       break;
                   }
               }
           }
       }
       for (int i = 0; i < arr.length; i++) {
           System.out.print(arr[i] + " ");
       }
    }
}
