package Queue;
import java.util.*;
public class ReverseKelemnts {
    public static void main(String[] args) {
        int k=3;
        Queue<Integer>q=new LinkedList<>();
        q.add(1);
        q.add(2);
        q.add(3);
        q.add(4);
        q.add(5);
        System.out.println(q);
        int n=q.size();
        Stack<Integer>st=new Stack<>();
        for(int i=0;i<n-k+1;i++){
            st.push(q.remove());
        }
       while(st.size()>0){
            q.add(st.pop());
        }
        for(int i=0;i<n-k;i++) {
            q.add(q.remove());
        }
        System.out.println(q);

    }
}
