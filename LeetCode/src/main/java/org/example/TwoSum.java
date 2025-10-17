package org.example;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class TwoSum {
    public static void main(String[] args) {
//        int arr[]={2,4,5,3,1};
        int target=9;
        int result[]=new int[2];
//        result=getByHashMap(arr,target);
//        System.out.println(Arrays.toString(result));
        int arr[]={1,2,3,4,5};
        result=getBySort(arr,target); //prefer if arr is sorted order
        System.out.println(Arrays.toString(result));
    }

    private static int[] getBySort(int[] arr, int target) {
        int result[]=new int[2];
        int left=0;
        int right=arr.length-1;

        for(int i=0;i<arr.length;i++){
            int value=arr[left]+arr[right];
          if(left==right && value==target){
              result[0]=left;
              result[1]=right;
              return result;
          }else{
              if(value>target){
                  right--;
              }else if(value<target){
                  left++;
              }else{
                  if(value==target){
                      result[0]=left;
                      result[1]=right;
                      return result;
                  }
              }
          }
        }

        return result;
    }

    private static int[] getByHashMap(int[] arr, int target) {
        Map<Integer,Integer> map=new HashMap<>();
        int result[]=new int[2];
        for(int i=0;i<arr.length;i++){
            int value=target-arr[i];
            if(map.containsKey(value)){
              result[0]=map.get(value);
              result [1]=i;
              return result;
            }
            map.put(arr[i],i); // key-data value-index
        }
        return  result;
    }


}
