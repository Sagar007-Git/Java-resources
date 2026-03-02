package ArraysAndTwoPointers_High;

import com.sun.source.tree.ReturnTree;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.MissingResourceException;

public class MaximumOfAllSubarraysOfSizeK {
    public static void main(String[] args) {
        int[] arr = {1, 3, 2, 1, 7, 3};
        int k = 3;
        int n = arr.length;
        System.out.println(fun(arr, k, n));

    }
    public static ArrayList<Integer> fun(int[] arr, int k, int n){
        ArrayList<Integer> res = new ArrayList<>(n-k+1);
        ArrayDeque<Integer> maxIndex = new ArrayDeque<>(k+1);
        for (int i = 0; i < n; i++) {
            if(!maxIndex.isEmpty() && maxIndex.peekFirst()<i-k+1) maxIndex.pollFirst();
            while (!maxIndex.isEmpty() && arr[maxIndex.peekLast()]<arr[i]) maxIndex.pollLast();
            maxIndex.add(i);
            if(i>=k-1) res.add(arr[maxIndex.peekFirst()]);
        }
        return res;
    }
}
