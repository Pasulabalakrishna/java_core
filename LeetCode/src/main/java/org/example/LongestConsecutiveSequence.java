package org.example;

import java.util.HashMap;
import java.util.Map;

public class LongestConsecutiveSequence {
    public static void main(String[] args) {
        int nums[] = {100, 4, 200, 1, 3, 2};
        int result = longestConsecutiveSequence(nums);
        System.out.println(result);
    }

    private static int longestConsecutiveSequence(int[] nums) {
        Map<Integer, Boolean> map = new HashMap<>();
        int result = 0;
        for (int num : nums) {
            map.put(num, false);
        }
        for (int num : nums) {
            int temp = num+1;
            int currentCount=1;
            while (map.containsKey(temp) && !map.get(temp)) {
                map.put(temp, true);
                currentCount++;
                temp++;
            }
            temp = num-1;
            while (map.containsKey(temp) && !map.get(temp)) {
                map.put(temp, true);
                currentCount++;
                temp--;
            }
            result=Math.max(currentCount,result);
        }
        return result;
    }
}
