package org.example;

import java.util.Arrays;

public class LongestCommonSubSequence {
    public static void main(String[] args) {
        String s1="aec";
        String s2="ace";

        int index1=s1.length()-1;
        int index2=s2.length()-1;
        int dp[][]=new int[s1.length()][s2.length()];
        for (int[] row : dp) {
            Arrays.fill(row, -1);
        }        int max=longComSubSeq(s1,s2,index1,index2,dp);
        System.out.println(max);

    }
    private static int longComSubSeq(String s1, String s2,int index1,int index2, int dp[][]) {
        if(index1<0 || index2<0){
            return 0;
        }
        if(dp[index1][index2]!=-1){
            return dp[index1][index2];
        }
        if(s1.charAt(index1) == s2.charAt(index2)){
            return dp[index1][index2]=1+longComSubSeq(s1,s2,index1-1,index2-1,dp);
        }else{
            return dp[index1][index2]= Math.max(longComSubSeq(s1,s2,index1,index2-1,dp)
            ,longComSubSeq(s1,s2,index1-1,index2,dp));
        }
    }
}
