package org.example;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Stack;

public class NoOfBits {
    public static void main(String[] args) {
        int n = 10;
        int result = noOfBits(n);
//      System.out.println(result);
        int revers = reversBits(n);
        System.out.println(revers);
    }

    private static int reversBits(int n) {
            int value = 0;
            Stack<Integer> digits = new Stack<>();
          for(int i=0;i<32;i++){
                digits.push(n % 2);
                n = n / 2;
            }
            int pow = 0;
            while(!digits.isEmpty()){
                value = value + (int) (digits.pop() * Math.pow(2, pow));
                pow++;
            }
            return value;
    }

    private static int noOfBits(int n) {
        int count = 0;
        while (n > 0) {
            if (n == 1) {
                count++;
                break;
            }
            if (n % 2 == 1) {
                count++;
            }
            n = n / 2;

        }
        return count;
    }
}
