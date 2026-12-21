import java.util.*;
public class PreviousSmallerElement017 {
    public static void main(String args[]) {
        int arr[] = {1, 6, 2};
        int n = arr.length;
        Stack<Integer> st = new Stack<>();
        ArrayList<Integer> ans = new ArrayList<>();
        st.push(arr[0]);
        ans.add(-1);
        
        for(int i=1;i<n;i++) {
            if(arr[i]>st.peek()) {
                ans.add(st.peek());
                st.push(arr[i]);
            }
            else {
                while(st.size()>0 && arr[i]<=st.peek()){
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
        System.out.println(ans);
    }
}