import java.util.ArrayList;
import java.util.Stack;

public class pushElementAtBottomUsingRecursion07 {

    public static void addAtbottom(Stack<Integer> st , int ele) {
        if(st.size()==0){
            st.push(ele);
            return;
        }
        int store = st.pop();
        addAtbottom(st, ele);
        st.push(store);
    }


    public static void main(String[] args) {
        Stack<Integer> st = new Stack<>();
        st.push(10);
        st.push(20);
        st.push(30);
        st.push(40);
        st.push(50);
        System.out.println(st);
        int ele = 5;
        Stack<Integer> temp = new Stack<>();

        // with the help of ArrayList - its very simple
        ArrayList<Integer> arr = new ArrayList<>();
        while(st.size()>0) {
            temp.push(st.pop());
        }
        // now add at the ele 
        st.push(ele);
        // now push all ele from temp stack to this og stack
        while(temp.size()>0) {
            st.push(temp.pop());
        }
        System.out.println(st);


        // using recursion 
        addAtbottom(st , ele);
        
    }
}
