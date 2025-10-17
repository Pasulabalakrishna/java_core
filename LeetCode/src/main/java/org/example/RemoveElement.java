package org.example;

public class RemoveElement {
    public static void main(String[] args) {
        int nums[] = {3, 2, 2, 3};
        int k = 3;
        int length = removeElement(nums, k);
        System.out.println(length);
    }

    private static int removeElement(int[] nums, int k) {
        int left = 0;
        int right = nums.length - 1;

        while (left <= right) {
            if (nums[right] == k) {
                nums[right] = '_';
                right--;
            } else {
                if (nums[left] == k) {
                    nums[left] = nums[right] + nums[left] - (nums[right] = nums[left]);
                }
                left++;
            }

        }
        return right + 1;
    }
}
