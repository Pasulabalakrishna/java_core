package org.example;

import java.util.Arrays;

public class ProductArray {
    public static void main(String[] args) {
        int arr[]={1,2,3,4};
//        int result[]=productOfArray(arr);  // it wont work if arry have zero {1,0,2,3} totala is 0 and in zero position 0/0 ans is 6 but it gives exception
//        System.out.println(Arrays.toString(result));
        int ans[]=productArry(arr);
        System.out.println(Arrays.toString(ans));
    }

    private static int[] productArry(int arr[]) {
        int left[]=new int[arr.length];
        int right[]=new int[arr.length];
        left[0]=1;
        right[arr.length-1]=1;
        for(int i=1;i<arr.length;i++){
            left[i]=left[i-1]*arr[i-1]; //ans of left and arr value, instead of calculate all
        }
        for(int i=arr.length-2;i>=0;i--){
            right[i]=right[i+1]*arr[i+1]; //ans of right and arr value, instead of calculate all
        }
        int result[]=new int[arr.length];
        for(int i=0;i<arr.length;i++){
            result[i]=left[i]*right[i];
        }
        return result;
    }

//    private static int[] productOfArray(int[] arr) {
//        int sum=1;
//        for(int i=0;i<arr.length;i++){
//            sum=sum*arr[i];
//        }
//        for(int i=0;i<arr.length;i++){
//            arr[i]=sum/arr[i];
//        }
//        return arr;
//
//    }
}
