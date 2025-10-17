package org.example;

public class LongestPalindromicSubString {
    public static void main(String[] args) {
        String str = "ABRBADAADAB";
        String result = longestPalindrom(str);
        System.out.println(result);
        System.out.println('d'-'a');
    }

    private static String longestPalindrom(String str) {

        if(str.length()<=1){
            return str;
        }
        String LPS = "";
        for (int i = 1; i < str.length(); i++) {
            //if palindrome is odd
            int left = i;
            int right = i;
            while (str.charAt(left) == str.charAt(right)) {
                left--;
                right++;
                if (left == -1 || right == str.length()) {
                    break;
                }
            }
            // get that palindromic sub string
            String palindrome = str.substring(left + 1, right);
            if (LPS.length() < palindrome.length()) {
                LPS = palindrome;
            }


            //same for even (if palindrome is even)
            left = i - 1;
            right = i;
            while (str.charAt(left) == str.charAt(right)) {
                left--;
                right++;
                if (left == -1 || right == str.length()) {
                    break;
                }
            }
            palindrome = str.substring(left + 1, right);
            if (LPS.length() < palindrome.length()) {
                LPS = palindrome;
            }
        }
        return LPS;
    }


}
