import java.util.*;

public class NextSmallerElement015 {
    public static void main(String args[]) {
        int arr[] = {4, 8, 5, 2, 25};
        Stack<Integer> st = new Stack<>();
        ArrayList<Integer> ans = new ArrayList<>();
        int n = arr.length;
        st.push(arr[n-1]);
        ans.add(-1);
        for(int i=n-2;i>=0;i--) {
            if(arr[i]>st.peek()){
                ans.add(st.peek());
                st.push(arr[i]);
            }
            else {
                while(st.size()>0 && arr[i]<=st.peek()) {
                    st.pop();
                }
                if(st.size()==0) {
                    ans.add(-1);
                    st.push(arr[i]);
                }
                else {
                    ans.add(st.peek());
                    st.push(arr[i]);
                }
            }
        }
        Collections.reverse(ans);
        System.out.println(ans);
        
    }
}