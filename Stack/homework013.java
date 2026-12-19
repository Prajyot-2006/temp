import java.util.*;
public class homework013 {
    public static void main(String args[]) {
        int n = 1234;
        Stack<Integer> st = new Stack<>();
        int max = -10000;
        while(n!=0) {
            int store = n%10;
            if(store>max) max = store;
            st.push(n%10);
            n = n/10;
        }
        System.out.println(st);

        while(st.size()>0) {
            int x = st.pop();
            for(int i=1; i<=max-x; i++) {
                System.out.print(" ");
            }

            for(int i=1; i<=x; i++) {
                System.out.print("*");
            }

            System.out.println();
        }


    }
}