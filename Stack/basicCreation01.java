import java.util.Stack;
public class basicCreation01 {
    public static void main(String args[]) {
        Stack<String> st = new Stack<>();
        st.push("Prajyot");
        st.push("Pranav");
        st.push("Mike");
        st.push("Khabib");
        st.push("Ippo");

        System.out.println(st.size());
        System.out.println(st);
        st.pop();
        
        System.out.println(st.size());
        System.out.println(st.peek());
        System.out.println(st.pop()); // it first prints and then removes the top most element
        String x = st.pop();  // it first stores and then removes the top ost element
        System.out.println(x);

    }
}