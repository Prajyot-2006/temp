class Node {
    int val;
    Node next;
    Node prev;
    Node(int val) {
        this.val = val;
    }
}

public class ReverseDoublyLL024 {
    public static void main(String args[]) {
        // 1 -> 2 -> 3 -> 4 -> 5
        Node n1 = new Node(1);
        Node n2 = new Node(2);
        Node n3 = new Node(3);
        Node n4 = new Node(4);
        Node n5 = new Node(5);

        // connections
        n1.next = n2;
        n1.prev = null;  // by default null no need to assign explicitly
        n2.next = n3;
        n2.prev = n1;
        n3.next = n4;
        n3.prev = n2;
        n4.next = n5;
        n4.prev = n3;
        n5.prev = n4;

        Node c = n1;
        Node p = null;
        Node f = null;
        while(c!=null) {
            f  = c.next;
            c.next = p;
            c.prev = f;
            p = c;
            c = f;
        }
        Node ans = p;
        while(ans!=null) {
            System.out.println(ans.val);
            ans = ans.next;
        }

    }
}
