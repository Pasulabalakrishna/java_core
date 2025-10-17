package org.example;

public class LongRepeateCharecterReplacement {
    public static void main(String[] args) {
        String s = "ABABBAAB";
        int k = 2;
        int longestValue = replacementCharector(s, k);

        System.out.println(longestValue);
    }

    private static int replacementCharector(String s, int k) {
        int maxFreq = 0;
        int maxWindow = 0;
        int left = 0;
        int freq[] = new int[26];
        for (int right = 0; right < s.length(); right++) {
            freq[s.charAt(right) - 'A']++;
            maxFreq = Math.max(maxFreq, freq[s.charAt(right)] - 'A');
            int length = right - left + 1;
            if (length - maxFreq > k) {
                freq[s.charAt(left) - 'A']--;
                left++;
            }
            length = right - left + 1;
            maxWindow = Math.max(maxWindow, length);
        }
        return maxWindow;
    }
}
