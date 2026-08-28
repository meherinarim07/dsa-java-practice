package Stack;
public class ArrayImplementation {
 public static class Stack{
     private int []arr=new int [10];
     int idx=0;
     void push(int x){
         arr[idx]=x;
         idx++;
     }
     int peek(){
         if(idx==0){
             System.out.println("Stack is empty!");
             return -1;
         }
         return arr[idx-1];
     }
     int pop(){
         if(idx==0){
             System.out.println("Stack is empty!");
             return -1 ;
         }
         int top=arr[idx-1];
         arr[idx-1]=0;
         idx--;
         return top;
     }
void display(){
         if(idx==0){
             System.out.println("Stack is empty!Nothing to display!");
             return;
         }
         for(int i=0;i<=idx-1;i++){
             System.out.println(arr[i]+" ");
         }
         System.out.println();
 }
     boolean isEmpty(){
         if(idx==0) return true;
         else return false;
     }
     boolean isFull(){
         if(idx==arr.length)return true;
         else return false;
     }
     int size(){
         return idx;
     }
     int capacity(){
         return arr.length;
     }
 }
    public static void main(String[] args) {
        Stack st=new Stack();
        System.out.println(st.isEmpty());
        System.out.println(st.isFull());
        st.display();
        st.push(5);
        System.out.println(st.size());
        System.out.println((st.capacity()));
        st.pop();
        st.peek();
        st.pop();
    }
}
