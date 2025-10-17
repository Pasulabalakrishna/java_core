package org.example;

public class MaxProductSubArray {
    public static void main(String[] args) {
//        int nums[]={2,3,-2,-5,6,-1,4};
        int nums[]={-2,0,-1};
        int max=maxProduct(nums);
        System.out.println(max);
    }

    private static int maxProduct(int[] nums) {
        int leftProd=1;
        int rightProd=1;
        int max=nums[0];
        for(int i=0;i<nums.length;i++){
          leftProd=leftProd==0?1:leftProd;
          rightProd=rightProd==0?1:rightProd;

          leftProd=leftProd*nums[i];
          rightProd=rightProd*nums[nums.length-1-i];
          max=Math.max(max,Math.max(leftProd,rightProd));
        }
        return max;
    }
}
