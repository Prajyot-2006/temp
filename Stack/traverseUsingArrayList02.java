import java.util.ArrayList;
import java.util.Stack;

public class traverseUsingArrayList02 {
    public static void main(String[] args) {
        Stack<Integer> st = new Stack<>();
        st.push(10);
        st.push(20);
        st.push(30);
        st.push(40);
        st.push(50);
        System.out.println(st);
        ArrayList<Integer> arr = new ArrayList<>();
        while(st.size()>0) {
            arr.add(st.pop());
        }
        System.out.println(arr);
        for(int i=arr.size()-1;i>=0;i--) {
            System.out.println(arr.get(i));
        }
    }
}
