
import java.util.Stack;

public class traverseUsingAnotherStack03 {
    public static void main(String[] args) {
        Stack<Integer> st = new Stack<>();
        st.push(10);
        st.push(20);
        st.push(30);
        st.push(40);
        st.push(50);
        System.out.println(st);
        System.out.println(st.size());

        Stack<Integer> temp = new Stack<>();
        while(st.size()>0) {
            temp.push(st.pop());
        }
        System.out.println(st);  // empty 
        while(temp.size()>0) {
            System.out.println(temp.peek());
            st.push(temp.pop());
        }
        System.out.println(st);   // not empty 

    }
}