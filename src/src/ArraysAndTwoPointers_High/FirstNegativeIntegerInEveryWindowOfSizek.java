package ArraysAndTwoPointers_High;

import java.util.ArrayList;

public class FirstNegativeIntegerInEveryWindowOfSizek {
    public static void main(String[] args) {
        int[] arr = {-8, 2, 3, -6, 1};
        int k = 2;
        int n = arr.length;;
        System.out.println(fun(arr, k, n));
    }

    public static ArrayList<Integer> fun(int[] arr, int k, int n){
        ArrayList<Integer> index = new ArrayList<>(k);
        ArrayList<Integer> res = new ArrayList<>(n-k+1);
        for (int i = 0; i < n; i++) {
            if(arr[i]<0) index.add(i);
            while (!index.isEmpty() && index.getFirst()<i-k+1) index.removeFirst();
            if(i>=k-1){
                if(index.isEmpty()) res.add(0);
                else res.add(arr[index.getFirst()]);
            }
        }
        return res;
    }
}

//   index > i-k+1  ---> checks is neg number index within the window size or no..!