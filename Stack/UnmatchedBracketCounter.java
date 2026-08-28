package Stack;
import java.util.*;

public class UnmatchedBracketCounter {
    public static void countUnmatchedBrackets(String str) {
        Stack<Character> stack = new Stack<>();
        int unmatchedClose = 0;

        for (char ch : str.toCharArray()) {
            if (ch == '(' || ch == '{' || ch == '[') {
                stack.push(ch);
            } else if (ch == ')' || ch == '}' || ch == ']') {
                if (!stack.isEmpty()) {
                    char top = stack.peek();
                    if ((ch == ')' && top == '(') ||
                            (ch == '}' && top == '{') ||
                            (ch == ']' && top == '[')) {
                        stack.pop(); // matched
                    } else {
                        unmatchedClose++; // mismatched closing
                    }
                } else {
                    unmatchedClose++; // no opening to match
                }
            }
        }

        int unmatchedOpen = stack.size();

        System.out.println("Unmatched opening brackets: " + unmatchedOpen);
        System.out.println("Unmatched closing brackets: " + unmatchedClose);
    }

    public static void main(String[] args) {
        String input = "(()))(";
        countUnmatchedBrackets(input);
    }
}
