package ArraysAndTwoPointers_High;

public class MaximumSumSubarrayOfSizeK {
    public static void main(String[] args) {
        int[] arr = {2, 5, 1, 8,2, 9, 1};
        int k = 3;
        System.out.println(fun(k,arr));
    }

    public static int  fun(int k, int[] arr){
        if(arr == null || k<=0 || arr.length<k) return 0;

        int maxSum = 0;
        for(int i=0; i<k; i++){
            maxSum+=arr[i];
        }
        int sum = maxSum;
        for (int i = k; i < arr.length ; i++) {
            sum = sum - arr[i-k] + arr[i];
            if(sum>maxSum)maxSum = sum;
        }

        return maxSum;
    }
}
