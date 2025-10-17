package org.example;

public class Anagram {
    public static void main(String[] args) {
        String str1="Cat";
        String str2="A ct";
        boolean result=isValidAnagram(str1,str2);
        System.out.println(result);
    }

    private static boolean isValidAnagram(String str1, String str2) {
        int counts[]=new int[26];
       str1=str1.replace(" ","").toLowerCase();
       str2=str2.replace(" ","").toLowerCase();
        for(int i=0;i<str1.length();i++) {
            counts[str1.charAt(i) - 'a']++;  //counts[index]=counts[index]+1; c-a=>67-65=> 2-->index
//            counts[str2.charAt(i)-'a']--;  // this is best to optimise the another loop
        }
        for(int i=0;i<str2.length();i++){
            counts[str2.charAt(i)-'a']--;
        }
        for(int count:counts){
            if(count!=0){
                return false;
            }
        }
        return true;
    }
}
