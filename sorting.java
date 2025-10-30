// import java.util.*;

/* 1. Bubble sort :- */
// public class sorting {
//     public static void main(String[] args) {
//         int[] arr = {2,6,3,7,4,9};
//         for(int i=0;i<arr.length;i++){
//             for(int j=i+1;j<arr.length;j++){
//                 if(arr[i]>arr[j]){
//                     int temp = arr[j];
//                     arr[j] = arr[i];
//                     arr[i] = temp;
//                 }
//             }
//         }
//         for(Integer i:arr){
//             System.out.print(i+" ");
//         }
//     }
// }

/* 2. selection sort :- */
public class sorting {
    public static void main(String[] args) {
        int[] arr = {3,9,2,8,3,6};
        for(int i=0;i<arr.length-1;i++){
            int min = i;
            for(int j=i+1;j<arr.length;j++){
                if(arr[j] < arr[min]){
                    min = j;
                }
            }
            int temp = arr[min];
            arr[min] = arr[i];
            arr[i] = temp;
        }
        for(Integer i:arr){
            System.out.print(i+" ");
        }
    }
    
}