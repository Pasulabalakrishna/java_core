package org.example;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class LonestIncreaseSubSequence {
    public static void main(String[] args) {
        int nums[]={1,7,8,4,5,6,-1,9};
        int longest=LongIncreSubSequence(nums); //with binary search
        System.out.println(longest);
    }

    private static int LongIncreSubSequence(int[] nums) {
        List<Integer> list=new ArrayList<>();
        for(int num:nums) {
            int position = Collections.binarySearch(list, num); // if not found it return -(position+1) so herr we are adding one, it return as negative so covering +1 we need to increase that
            if(position<0){
                position=-(position+1); // if key not found
            }
            if(position==list.size()){
                list.add(num);
            }else {
                list.set(position,num);
            }

        }
        return list.size();
    }
}
