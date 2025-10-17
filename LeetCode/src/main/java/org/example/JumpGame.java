package org.example;

import java.util.Collections;

public class JumpGame {
    public static void main(String[] args) {
        int nums[] = {2, 2, 2, 0, 4};
        System.out.println(jump(nums));
    }

    private static boolean jump(int[] nums) {
        int max = 0;
        for (int i = 0; i < nums.length; i++) {
            if (i > max) {
                return false;
            }
            max = Math.max(max, i + nums[i]);

        }
        return true;
    }
}
