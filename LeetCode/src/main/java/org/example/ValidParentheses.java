package org.example;

import java.util.Stack;

public class ValidParentheses {
    public static void main(String[] args) {
        String s = "{[]}";
        boolean result = isValid(s);
        System.out.println(result);
    }

    private static boolean isValid(String s) {
        Stack stack = new Stack();
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (ch == '{' || ch == '[' || ch == '(') {
                stack.push(ch);

            } else {
                if (stack.isEmpty()) {
                   return false;
                }
                char newCh = (char) stack.pop();
                if (ch==')' && newCh != '(' || ch=='}' && newCh != '{' || ch==']' && newCh != '[') {
                    return false;
                }
            }
        }
        return stack.isEmpty();
    }
}
