class Node {
    int val;
    Node next;
    Node prev;
    Node(int val) {
        this.val = val;
    }
}

public class DoublyLL021 {
    public static void main(String args[]) {

        // 1 -> 2 -> 3 -> 4 -> 5
        Node n1 = new Node(1);
        Node n2 = new Node(2);
        Node n3 = new Node(3);
        Node n4 = new Node(4);
        Node n5 = new Node(5);

        // connections
        n1.next = n2;
        n1.prev = null;
        n2.next = n3;
        n2.prev = n1;
        n3.next = n4;
        n3.prev = n2;
        n4.next = n5;
        n4.prev = n3;
        n5.prev = n4;

        System.out.println("n5 ka next : " + n5.next);  // no need to write n5.next = null coz its already null by default (its the basic of LL)

        Node temp = n1;
        while(temp!=null) {  // when temp==null then loop will end , why null ? coz every linkedlist's last node's reference is null
            System.out.println(temp.val);
            temp = temp.next;   // Very Important a = b , a ke andar b ko dedo 
        }
        
    }
}