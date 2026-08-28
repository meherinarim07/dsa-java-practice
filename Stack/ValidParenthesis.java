package Stack;
import java.util.*;
public class ValidParenthesis {
    public static boolean isBalanced(String str){
        Stack<Character>st=new Stack<>();
        int n=str.length();
        for(int i=0;i<n;i++){
            char ch=str.charAt(i);
            if(ch=='('||ch=='{'||ch=='['){
                st.push(ch);
            }
            else{
                if(st.size()==0)return false;
                else {
                    char top = st.pop();
                    if ((ch == ')' && top != '(') ||
                            (ch == '}' && top != '{') ||
                            (ch == ']' && top != '[')) {
                        return false;
                    }


                }
            }
        }
        if(st.size()>0) return false;
        else return true;

    }

    public static void main(String[] args) {
        String str="({}[]())";
        System.out.println(isBalanced(str));
    }

}
