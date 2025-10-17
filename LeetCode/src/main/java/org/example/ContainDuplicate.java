package org.example;

import java.util.HashMap;
import java.util.Map;

public class ContainDuplicate {
    public static void main(String[] args) {
        int arr[]={1,2,3,1};
        boolean result=containDuplicate(arr);
        System.out.println(result);

    }

    private static boolean containDuplicate(int arr[]) {

        Map<Integer,Integer> map=new HashMap<>(); //use this if you want to return index of that numbers other wise use Hashset
        for(int i=0;i<arr.length;i++){
            if(map.containsKey(arr[i])){
                return true;
            }
            map.put(arr[i],i);
        }
        return false;
    }
}
