package org.example;

public class Palindrome {
    public static void main(String[] args) {
        String s="m adam";
        boolean result=isPalindrome(s);
        System.out.println(result);
    }

        private static boolean isPalindrome(String s) {
            s = s.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();
            int left = 0;

            int right = s.length() - 1;
            while (left <= right) {
                if (!(s.charAt(left) == s.charAt(right))) {
                    return false;
                }
                left++;
                right--;
            }
            return true;
        }

//    private static boolean isPalindrome(String s) {
//        s = s.toLowerCase();
//        int left = 0;
//        int right = s.length() - 1;
//
//        while (left <= right) {
//            // Skip non-alphanumeric characters from left
//            while (left < right && !Character.isLetterOrDigit(s.charAt(left))) {
//                left++;
//            }
//
//            // Skip non-alphanumeric characters from right
//            while (left < right && !Character.isLetterOrDigit(s.charAt(right))) {
//                right--;
//            }
//
//            // Compare characters
//            if (s.charAt(left) != s.charAt(right)) {
//                return false;
//            }
//            left++;
//            right--;
//        }
//
//        return true;
//    }

}
