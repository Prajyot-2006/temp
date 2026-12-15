import java.util.Stack;

public class reverseStack05 {
    public static void main(String[] args) {
        
        Stack<Integer> st = new Stack<>();
        st.push(10);
        st.push(20);
        st.push(30);
        st.push(40);
        st.push(50);
        System.out.println(st);

/* 
        // using AL
        ArrayList<Integer> arr = new ArrayList<>();
        while(st.size()>0) {
            arr.add(st.pop());
        }
        System.out.println(arr);
        int size = arr.size();
        int i = 0;
        while(size>0) {
            st.push(arr.get(i));
            i++;
            size--;
        }
        System.out.println(st);
*/
        // using stack's
        Stack<Integer> temp = new Stack<>();
        while(st.size()>0) {
            temp.push(st.pop());
        }
        System.out.println(temp);
        Stack<Integer> temp2 = new Stack<>();
        while(temp.size()>0) {
            temp2.push(temp.pop());
        }
        System.out.println(temp2);

        while(temp2.size()>0) {
            st.push(temp2.pop());
        }
        System.out.println(st);

        

    }
}
