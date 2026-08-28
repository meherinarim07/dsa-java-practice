package Stack;

import java.util.*;

public class MinBracketRemovals {
    public static int minRemovals(String str) {
        Stack<Character> stack = new Stack<>();
        int unmatched = 0;

        for (char ch : str.toCharArray()) {
            if (ch == '(' || ch == '{' || ch == '[') {
                stack.push(ch);
            } else if (ch == ')' || ch == '}' || ch == ']') {
                if (stack.isEmpty()) {
                    unmatched++; // No opening bracket to match
                } else {
                    char top = stack.pop();
                    if ((ch == ')' && top != '(') ||
                            (ch == '}' && top != '{') ||
                            (ch == ']' && top != '[')) {
                        unmatched++; // Mismatched pair
                    }
                }
            }
        }

        // Remaining opening brackets in stack are unmatched
        return unmatched + stack.size();
    }

    public static void main(String[] args) {
        String str = "{}(]{)";
        System.out.println("Minimum removals needed: " + minRemovals(str));
    }
}