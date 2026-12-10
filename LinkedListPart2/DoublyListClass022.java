class ListNode {
    int val;
    ListNode next;
    ListNode prev;
    ListNode(int val) {
        this.val = val;
    }
}

class DLL {
    ListNode head;
    ListNode tail;
    int size;
    void insertAtHead(int val) {
        ListNode temp = new ListNode(val);
        if(head==null) {
            head = tail = temp;
        }
        else {
            temp.next = head;
            head.prev = temp;
            head = temp;
        }
        size++;
    }

    void insertAtTail(int val) {
        ListNode temp = new ListNode(val);
        if(head==null) {
            head = tail = temp;
        }
        else {
            tail.next = temp;
            temp.prev = tail;
            tail = temp;
        }
        size++;
    }

    void deleteAtHead() {
        if(size==0) {
            System.out.println("List is Empty");
            return;
        }
        if(size==1) head = tail = null;
        else {
            head = head.next;
            head.prev = null;
        }
        size--;
    }

    void deleteAtTail() {
        if(size==0) {
            System.out.println("List is Empty");
            return;
        }
        if(size==1) head = tail = null;
        else {
            tail = tail.prev;
            tail.next = null;
        }
        size--;
    }

    void insert(int idx , int val) {
        if(idx<0 || idx>size) {
            System.out.println("Invalid Index");
            return;
        }
        if(idx==0) {
            insertAtHead(val);
            return;
        }
        if(idx==size) {
            insertAtTail(val);
            return;
        }
        ListNode a = new ListNode(val);
        ListNode temp = head;
        for(int i=0;i<idx;i++) {  // 10 20 30 40
            temp = temp.next;
        }
        temp.prev.next = a;
        a.prev = temp.prev;
        a.next = temp;
        temp.prev = a;
        size++;
    }

    void delete(int idx) {
        // homework do it by urself
    }

    void display() {
        ListNode temp = head;
        while(temp!=null) {
            System.out.print(temp.val + " ");
            temp = temp.next;
        }
        System.out.println();
    }

    void displayReverse() {
        ListNode temp = tail;
        while(temp!=null) {
            System.out.print(temp.val + "");
            temp = temp.prev;
        }
        System.out.println();
    }
}

public class DoublyListClass022 {
    public static void main(String[] args) {
        DLL list1 = new DLL();
        list1.insertAtTail(10);
        list1.insertAtTail(20);
        list1.insertAtTail(30);
        list1.insertAtTail(40);
        list1.insertAtTail(50);
        list1.insertAtTail(60);
        
        list1.insert(3, 70);
        list1.display();

    }
}
