package org.example;

public class HouseRobber {
    public static void main(String[] args) {
        int num[]={2,7,3,1,4,2,1,8};
        int result=maxLoot(num);
        System.out.println(result);
    }

    private static int maxLoot(int[] num) {
        int max=0;
        for(int i=1;i<num.length-1;i=i+2){
          if(num[i]+num[i-1]>num[i-1]+num[i+1]){
              max=max+num[i];
          }
        }
        return max;
    }
}
