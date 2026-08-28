package Stack;
import java.util.*;

public class FirstInvalidBracket {
    public static int findFirstInvalid(String str) {
        Stack<Integer> indexStack = new Stack<>();
        Stack<Character> charStack = new Stack<>();

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);

            if (ch == '(' || ch == '{' || ch == '[') {
                charStack.push(ch);
                indexStack.push(i);
            } else if (ch == ')' || ch == '}' || ch == ']') {
                if (charStack.isEmpty()) return i;

                char top = charStack.pop();
                int topIndex = indexStack.pop();

                if ((ch == ')' && top != '(') ||
                        (ch == '}' && top != '{') ||
                        (ch == ']' && top != '[')) {
                    return i;
                }
            }
        }

        // If unmatched opening brackets remain
        if (!indexStack.isEmpty()) return indexStack.peek();

        return -1; // All brackets matched
    }

    public static void main(String[] args) {
        String str = "({[)]}";
        int result = findFirstInvalid(str);
        System.out.println("First invalid bracket at index: " + result);
    }
}
