package org.example;

import java.util.Arrays;

public class DecodeWays {
    public static void main(String[] args) {
        String s = "11106";
        int ways = decodeWays(s);
        System.out.println(ways);
    }

    private static int decodeWays(String s) {
        int ways[] = new int[s.length() + 1];
        ways[0] = 1;
        ways[1] = s.charAt(0) == '0' ? 0 : 1;
            for (int i = 2; i <=s.length(); i++) {
                int oneDigit = Integer.valueOf(s.substring(i-1, i));
                int twoDigits = Integer.valueOf(s.substring(i - 2, i ));
                if (oneDigit >= 1) {
                    ways[i] =ways[i]+ways[i - 1];
                }
                if(twoDigits>=10 && twoDigits<=26){
                    ways[i]=ways[i]+ways[i-2];
                }
            }
        System.out.println(Arrays.toString(ways));
        return ways[s.length()];

    }
}
