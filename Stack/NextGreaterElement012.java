import java.util.*;
// refer LC - 496. Next Greater Element I
public class NextGreaterElement012 {
    public static void main(String args[]) {
        int arr1[] = {4,1,2};
        int arr2[] = {1,3,4,2};

        int n1 = arr1.length;
        int n2 = arr2.length;
        ArrayList<Integer> arr = new ArrayList<>();
        for(int i=0;i<n1;i++) {
            int store = arr1[i];
            for(int j=0;j<n2;j++) {
                if(arr2[j]==store) {
                    int idx = j;
                    int temp = -1;
                    while(idx<n2) {
                        if(arr2[idx]>store) {
                            temp = arr2[idx];
                            arr.add(temp);
                            break;
                        }
                        idx++;
                    }
                    if(idx>=n2 && temp==-1) {
                        arr.add(temp);
                        idx = -1;
                    }
                }
            }
        }    
        System.out.println(arr);   
        // for stack impleentation refer gfg soln -  
    }
}