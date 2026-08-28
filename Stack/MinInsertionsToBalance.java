package Stack;
public class MinInsertionsToBalance {
    public static int minInsertions(String s) {
        int openNeeded = 0;
        int closeNeeded = 0;

        for (char ch : s.toCharArray()) {
            if (ch == '(') {
                closeNeeded++; // expects a ')'
            } else if (ch == ')') {
                if (closeNeeded > 0) {
                    closeNeeded--; // matched
                } else {
                    openNeeded++; // need to insert '('
                }
            }
        }

        return openNeeded + closeNeeded;
    }

    public static void main(String[] args) {
        String input = "())(";
        System.out.println("Minimum insertions needed: " + minInsertions(input));
    }
}
