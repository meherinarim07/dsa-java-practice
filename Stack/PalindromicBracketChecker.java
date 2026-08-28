package Stack;
import java.util.Stack;

public class PalindromicBracketChecker {

    // Check if the string is symmetric (palindromic)
    public static boolean isPalindromic(String str) {
        String reversed = new StringBuilder(str).reverse().toString();
        return str.equals(reversed);
    }

    // Optional: Check if the bracket sequence is valid
    public static boolean isValid(String str) {
        Stack<Character> stack = new Stack<>();

        for (char ch : str.toCharArray()) {
            if (ch == '(' || ch == '{' || ch == '[') {
                stack.push(ch);
            } else if (ch == ')' || ch == '}' || ch == ']') {
                if (stack.isEmpty()) return false;
                char top = stack.pop();
                if ((ch == ')' && top != '(') ||
                        (ch == '}' && top != '{') ||
                        (ch == ']' && top != '[')) {
                    return false;
                }
            }
        }

        return stack.isEmpty();
    }

    // Combined check: symmetric and valid
    public static boolean isSymmetricAndValid(String str) {
        return isPalindromic(str) && isValid(str);
    }

    public static void main(String[] args) {
        String input = "({[]})";

        System.out.println("Is palindromic? " + isPalindromic(input));
        System.out.println("Is valid? " + isValid(input));
        System.out.println("Is symmetric and valid? " + isSymmetricAndValid(input));
    }
}
