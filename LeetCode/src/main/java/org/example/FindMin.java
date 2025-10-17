package org.example;

public class FindMin {
    public static void main(String[] args) {
        int nums[] = {5, 6, 7, 8, 9, 1, 2, 3};
        int result = fingMin(nums);
        System.out.println(result);
    }

    private static int fingMin(int[] nums) {
        int left = 0;
        int right = nums.length - 1;
        while (left < right) {
            int mid = left + (right - left) / 2;
            if (nums[mid] > nums[right]) {
                left = mid + 1;
            } else {
                right = mid;
            }
        }
        return nums[right];
    }
// find the target in sorted arry, didnt solved


//    public int search(int[] nums, int target) {
//        int left = 0;
//        int right = nums.length - 1;
//        while (left < right) {
//            int mid = left + (right - left) / 2;
//            if (nums[mid] == target) {
//                return mid;
//            }
//            else  {
//                if (nums[right] <= target) {
//                    left = mid + 1;
//                } else {
//                    right = mid;
//                }
//            }
//        }
//        return nums[right]==target?right:-1;
//}
}
