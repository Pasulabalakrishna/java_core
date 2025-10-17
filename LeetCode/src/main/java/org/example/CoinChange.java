package org.example;

public class CoinChange {
    public static void main(String[] args) {
        int coins[]={1,5,6,9};
        int target=11;
        int min=minCoins(coins,target);
        System.out.println(min);
    }
    private static int minCoins(int[] coins,int target) {
       int dp[]=new int[target+1];
       for(int i=1;i<=target;i++){
           dp[i]= target+1; // 12 ,  min is not more than 12
           for(int coin:coins){
               if(coin<=i){
                   dp[i]=Math.min(dp[i],1+dp[i-coin]);
               }
           }
       }
        return dp[target]  >target?-1:dp[target];
    }
}
