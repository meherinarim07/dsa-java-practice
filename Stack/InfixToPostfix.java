package Stack;
import java.util.*;
public class InfixToPostfix {
    public static void main(String[] args) {
        String infix = "A*(X+(B^C-B*X+B/C%X))+A";//wrong code
        System.out.println(infix);
        Stack<String>val=new Stack<>();
        Stack<Character>op=new Stack<>();
        for(int i=0;i<infix.length();i++) {
            char ch = infix.charAt(i);
            int ascii = (int) ch;
           // if (ascii >= 48 && ascii <= 57) {
            if (Character.isLetterOrDigit(ch)) {

                String s = "" + ch;
                val.push(s);
            } else if (op.isEmpty() || ch == '(' || op.peek() == '(') {
                op.push(ch);
            } else if (ch == ')') {
                while (!op.isEmpty() && op.peek() != '(') {
                    if (val.size() < 2) break;
                    String v2 = val.pop();
                    String v1 = val.pop();
                    char o = op.pop();
                    String t = v1 + v2 + o;
                    val.push(t);
                }
                if (!op.isEmpty()) op.pop();
                // op.pop();
            } else {
                if (ch == '+' || ch == '-') {
                    if (val.size() < 2) break;
                    String v2 = val.pop();
                    String v1 = val.pop();
                    char o = op.pop();
                    String t = v1 + v2 + o;
                    val.push(t);
                    op.push(ch);
                }
                if (ch == '*' || ch == '/') {
                    if (op.peek() == '*' || op.peek() == '/') {
                        if (val.size() < 2) break;
                        String v2 = val.pop();
                        String v1 = val.pop();
                        char o = op.pop();
                        String t = v1 + v2 + o;
                        val.push(t);
                        op.push(ch);
                    } else op.push(ch);
                }
            }
        }
        while(val.size()>1 && !op.isEmpty()){
            String v2=val.pop();
            String v1=val.pop();
            char o=op.pop();
            String t=v1+v2+o;
            val.push(t);
        }
        String postfix=val.pop();
        System.out.println(postfix);
    }
}
