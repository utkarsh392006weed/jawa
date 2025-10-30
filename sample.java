// 1. Pairs in an array and no of pairs :-
// public class sample {
//     public static void main(String[] args){
//         int[] arr = {2,4,6,8,10};
//         for(int i=0;i<arr.length;i++){
//             for(int j=i+1;j<arr.length;j++){
//                 System.out.print("("+arr[i]+","+arr[j]+") ");
//             }
//             System.out.println();
//         }
//         // No. of pairs in an array (n*(n-1))/2
//         System.out.print((arr.length*(arr.length-1))/2);
//     }
// }

// 2. Subarrays of an array brute :-
// public class sample {
//    public static void main(String[] args) {
//         int[] arr = {2,4,6,8,10};
//         int n = arr.length;
//         for(int i=0; i<n ; i++){
//             for(int j=i;j<n;j++){
//                 for(int k=i;k<=j;k++){
//                     System.out.print(arr[k]+" ");
//                 }
//                 System.out.println();
//             }
//         }
//    }
// }

/* Largest Subarray sum O(n^2) :- */
// public class sample {
//     public static void main(String[] args) {
//         int[] arr = {1,-2,3,4,5,-6,-8,};
//         int n = arr.length;
//         int maxsum = 0;
//         for(int i=0;i<n;i++){u
//             int sum = 0;
//             for(int j=i;j<n;j++){
//                 sum+=arr[j];
//                 System.out.println(sum);
//                 if(sum > maxsum){
//                     maxsum = sum;
//                 }
//             }
//         }
//         System.out.println("Max Sum : "+maxsum);
//     }
// }


/* 3. kadanes algorithm for maximum subarray sum :- */
// public class sample {
//     public static void main(String[] args) {
//         int[] arr = {2,-1,5,-3,6,1,-4,-1};
//         int maxsum = Integer.MIN_VALUE;
//         int currsum = 0;
//         for(int i=0;i<arr.length;i++){
//             currsum += arr[i];
//             if(currsum < 0){
//                 currsum = 0;
//             }
//             maxsum = Math.max(currsum, maxsum);
//         }
//  //if array contain only -ve numbers then maxsum will be 0 to counter this find the min -ve number :-
//         if(maxsum == 0){
//             int min = arr[0];
//             for(int i=0;i<arr.length;i++){
//                 if(arr[i]> min){
//                     min = arr[i];
//                 }
//             }
//             System.out.println("Thr maximum subarray  sum is :"+min);
//         }
//         else{
//             System.out.println("Thr maximum subarray sum is :"+maxsum);
//         }
//     }
// }


/* 4. Trapping rainwater :- */
// public class sample{
//     public static int trapped_water(int[] height){
//         int n = height.length;

//         int[] leftmax = new int[n];
//         leftmax[0] = height[0];
//         for(int i=1;i<n;i++){
//             leftmax[i] = Math.max(height[i], leftmax[i-1]);
//         }

//         int[] rightmax = new int[n];
//         rightmax[n-1] = height[n-1];
//         for(int i=n-2;i>=0;i--){
//             rightmax[i] = Math.max(height[i],rightmax[i+1]);
//         }

//         int totalwater = 0;
//         for(int i=0;i<n;i++){
//             totalwater += Math.min(leftmax[i],rightmax[i]) - height[i];
//         }
//         return totalwater;
//     }
//     public static void main(String[] args) {
//         int[] height = {4,1,2,5,3,2,5};
//         System.out.println(trapped_water(height));
//     }
// }

/*5. Stock buy and sell */
// public class sample {
//     public static int stockbuynsell(int[] arr){
//         int buyprice = Integer.MAX_VALUE;
//         int maxprofit = 0;
//         for(int i=0;i<arr.length;i++){
//             if(buyprice < arr[i]){
//                 int profit = arr[i] - buyprice ;
//                 maxprofit = Math.max(maxprofit, profit);
//             }
//             else{
//                 buyprice = arr[i];
//             }
//         }
//         return maxprofit;
//     }
//     public static void main(String[] args) {
//         int[] arr = {7,1,3,5,4,6};
//         System.out.println(stockbuynsell(arr));
//     }
// }

/* 6. First and last occurence of an element in a sorted array :- */
// class sample{
//     public static int firstoccurence(int[] arr, int target){
//         int left = 0, right = arr.length-1;
//         int first = -1;
//         while(left <= right){
//             int mid = (left + right)/2;
//             if(arr[mid] == target){
//                 first = mid;
//                 right = mid-1;
//             }
//             else if(arr[mid] > target){
//                 right = mid-1;
//             }
//             else{
//                 left = mid+1;
//             }
//         }
//         return first;
//     }
//     public static int lastoccurence(int[] arr, int target){
//         int left = 0, right = arr.length-1;
//         int last = -1;
//         while(left <= right){
//             int mid = (left + right)/2;
//             if(arr[mid] == target){
//                 last = mid;
//                 left = mid+1;
//             }
//             else if(arr[mid] > target){
//                 right = mid-1;
//             }
//             else{
//                 left = mid+1;
//             }
//         }
//         return last;
//     }
//     public static void main(String[] args) {
//         int[] arr = {1,1,1,1,1,1,1,1,1,1};
//         int target = 1;
//         System.out.println("First occurence : "+firstoccurence(arr, target));
//         System.out.println("Last occurence : "+lastoccurence(arr, target));
//     }
// }

/*7. Search in rotated sorted array */
// public class sample {
//     public static void main(String[] args) {
//         int[] arr = {4,5,6,7,8,9,1,2,3};
//         int target = 6;
//         int left = 0, right = arr.length-1;
//         while(left <= right){
//             int mid = (left + right)/2;
//             if(arr[mid] == target){
//                 System.out.println(mid);
//                 return;
//             }
//             else if(arr[left] <= arr[mid]){
//                 if(arr[left] <= target && target < arr[mid]){
//                     right = mid-1;
//                 }
//                 else{
//                     left = mid+1;
//                 }
//             }
//             else{
//                 if(arr[mid] < target && target <= arr[right]){
//                     left = mid+1;
//                 }
//                 else{
//                     right = mid-1;
//                 }
//             }
//         }
//         System.out.println(-1);
//     }
// }

/*8. Increasing triplet subset */
public class sample {
    public static void main(String[] args){
        int[] arr = {3,1,5,7,9,2,4};
        int n = arr.length;
        int first = Integer.MAX_VALUE;
        int second = Integer.MAX_VALUE;
        for(int i=0; i<n; i++){
            if(arr[i] <= first){
                first = arr[i];
            }
            else if(arr[i] <= second){
                second = arr[i];
            }
            else{
                System.out.println(first+" "+second+" "+arr[i]);
                return;
            }
        }
        
    }
}