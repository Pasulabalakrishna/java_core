package org.example;

public class ClimbStairs {
    public static void main(String[] args) {
        int number=3;
        System.out.println(climbStairs(number));
    }

    private static int climbStairs(int number) {
        int arr[]=new int[number];

        if(number==1){
            return number;
        }else {
            arr[0]=1;
            arr[1]=2;
            for (int i = 2; i < number; i++) {
                arr[i] = arr[i - 1] + arr[i - 2];
            }
            return arr[number-1];
        }
    }
}
