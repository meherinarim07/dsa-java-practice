package Stack;
import java.util.*;

public class MinRemoveToMakeValid {
    public static String removeInvalidBrackets(String s) {
        Stack<Integer> stack = new Stack<>();
        Set<Integer> removeIndices = new HashSet<>();

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            if (ch == '(') {
                stack.push(i);
            } else if (ch == ')') {
                if (!stack.isEmpty()) {
                    stack.pop(); // matched
                } else {
                    removeIndices.add(i); // unmatched ')'
                }
            }
        }

        // Add remaining unmatched '(' indices
        while (!stack.isEmpty()) {
            removeIndices.add(stack.pop());
        }

        // Build final string
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < s.length(); i++) {
            if (!removeIndices.contains(i)) {
                result.append(s.charAt(i));
            }
        }

        return result.toString();
    }

    public static void main(String[] args) {
        String input = "a)b(c)d";
        System.out.println("Corrected string: " + removeInvalidBrackets(input));
    }
}
