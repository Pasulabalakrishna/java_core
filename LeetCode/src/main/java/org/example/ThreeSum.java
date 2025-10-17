package org.example;

import java.util.*;

public class ThreeSum {
    public static void main(String[] args) {
        int nums[] = {-1, 0, 1, 2, -1, -4};
        List<List<Integer>> result = sumOfThree(nums);
        System.out.println(result);
    }

    private static List<List<Integer>> sumOfThree(int[] nums) {
        Set<List<Integer>> set = new HashSet<>();
        Arrays.sort(nums);
        for (int i = 0; i < nums.length - 2; i++) {
            int left = i + 1;
            int right = nums.length-1;
            while (left < right) {
                int sum = nums[i] + nums[left] + nums[right];
                if (sum == 0) {
                    ArrayList<Integer> list=new ArrayList<>();
                    list.add(nums[i]);
                    list.add(nums[left]);
                    list.add(nums[right]);
                    set.add(list);
                    left++;
                    right--;
//                  result.add(Arrays.asList(nums[i],nums[left],nums[right]));
                }else {
                    if(sum<0){
                        left++;
                    }else{
                        right--;
                    }
                }
            }
        }
        return new ArrayList<>(set);
    }
}
