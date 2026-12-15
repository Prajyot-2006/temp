import java.util.Stack;
// means get any element of stack 

public class peekAtanyPosition04 {
    public static void main(String[] args) {
        Stack<Integer> st = new Stack<>();
        st.push(10);    // 0
        st.push(20);    // 1
        st.push(30);    // 2
        st.push(40);    // 3
        st.push(50);    // 4
        System.out.println(st);
        int index = 3;
        int temp = st.size() - (index + 1);
        while(temp!=0) {
            st.pop();
            temp--;
        }
        System.out.println(st.peek());
        
    }
}
