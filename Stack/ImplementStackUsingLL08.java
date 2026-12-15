
class Node {
    int val;
    Node next;
    Node(int val) {
        this.val = val;
    }
}

class MyStack {
    Node head;
    int len;
    int peek() {
        if(len==0) {
            System.out.println("Stakc is Empty");
            return -1;
        }
        return head.val;
    }
    void push(int ele) {  // addAtHead
        Node temp = new Node(ele);
        temp.next = head;
        head = temp;
        len++;
    }

    void pop() {  // deleteAtHead
        if(len==0) {
            System.out.println("Stack is Empty");
            return;
        }
        head = head.next;
        len--;
    }

    int size() {
        return len;
    }
    void display() {
        Node temp = head;
        while(temp!=null) {
            System.out.println(temp.val);
            temp = temp.next;
        }
    }
}


public class ImplementStackUsingLL08 {
    public static void main(String[] args) {
        MyStack st = new MyStack();
        st.pop();
        st.push(10);
        st.push(20);
        st.push(30);
        st.push(40);
        st.push(50);
        st.push(60);
        st.display();
        System.out.println(st.size());
        
    }
}
