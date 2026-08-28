package Stack;
public class BracketTypeCounter {
    public static void countBracketTypes(String str) {
        int openRound = 0, closeRound = 0;
        int openCurly = 0, closeCurly = 0;
        int openSquare = 0, closeSquare = 0;

        for (char ch : str.toCharArray()) {
            switch (ch) {
                case '(': openRound++; break;
                case ')': closeRound++; break;
                case '{': openCurly++; break;
                case '}': closeCurly++; break;
                case '[': openSquare++; break;
                case ']': closeSquare++; break;
            }
        }

        System.out.println("Bracket Type Summary:");
        System.out.println("() → Total: " + (openRound + closeRound) +
                ", Matched: " + Math.min(openRound, closeRound) +
                ", Unmatched: " + Math.abs(openRound - closeRound));

        System.out.println("{} → Total: " + (openCurly + closeCurly) +
                ", Matched: " + Math.min(openCurly, closeCurly) +
                ", Unmatched: " + Math.abs(openCurly - closeCurly));

        System.out.println("[] → Total: " + (openSquare + closeSquare) +
                ", Matched: " + Math.min(openSquare, closeSquare) +
                ", Unmatched: " + Math.abs(openSquare - closeSquare));
    }

    public static void main(String[] args) {
        String input = "({[)]})";
        countBracketTypes(input);
    }
}
