package org.example;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class MergeIntervals {
    public static void main(String[] args) {
        int arr[][]={{1,3},{2,6},{11,18},{8,10}};
        List<int[]> result=mergeIntervals(arr);
        for(int[] i: result){
            System.out.println(Arrays.toString(i));
        }
    }

    private static List<int[]> mergeIntervals(int[][] arr) {

        List<int[]> result=new ArrayList<>();
        Arrays.sort(arr, Comparator.comparingInt(i->i[0]));
        int interval[]=arr[0];
        result.add(interval);
        for(int[] i:arr){
          if(interval[1]>=i[0]){
              interval[1]=i[1];
          }else{
              interval=i;
              result.add(interval);
          }
      }
        return result;
    }
}
