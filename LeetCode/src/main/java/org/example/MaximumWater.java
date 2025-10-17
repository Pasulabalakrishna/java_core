package org.example;

public class MaximumWater {
    public static void main(String[] args) {
        int height[]={1,8,6,2,5,4,8,3,7};
        int result=findMaxWater(height);
        System.out.println(result);
    }

    private static int findMaxWater(int[] height) {
        int area=0;
        int left=0;
        int right=height.length-1;
        while(left<right){
            int length=Math.min(height[left],height[right]);
            int width=right-left;
           int total=length*width;
           area=Math.max(total,area);
            if(height[left]<height[right]){
                left++;
            }else{
                right--;
            }
        }
        return area;
    }
}
