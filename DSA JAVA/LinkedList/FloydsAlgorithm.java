package dsa_java.linkedlist;

public class FloydsAlgorithm {
    public class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    static Node head;
    static Node tail;
    static int size;

    public void addFirst(int data){
        Node newNode = new Node(data);
        size++;
        if(head == null){
            head = tail = newNode;
            return;
        }
        newNode.next = head;
        head = newNode;
    }

    public void addLast(int data) {
        Node newNode = new Node(data);
        size++;
        if (head == null) {
            head = tail = newNode;
            return;
        }
        tail.next = newNode;
        tail = newNode;
    }

    public boolean detectcycle(){
        Node slow = head;
        Node fast = head;

        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
            if(fast == slow){
                return true;
            }
        }
        return false;
    }

    public void print(){
        Node temp = head;
        if(head == null){
            System.out.println("Linkedlist is Empty");
            return;
        }

        while (temp != null ) {
            System.out.print(temp.data+"->");
            temp = temp.next;
        }
        System.out.println("null");
    }

    public void removecycle(){
        Node slow = head;
        Node fast = head;
        boolean cycle = false;
        while(fast != null && fast.next != null){
            slow = slow.next;
            fast = fast.next.next;
            if(fast == slow){
                cycle = true;
                break;
            }
        }
        if(!cycle){
            System.out.println("Cycle not exists");
            return;
        }
        slow = head;
        Node prev = null;
        while (slow != fast) {
            slow = slow.next;
            prev = fast;
            fast = fast.next;
        }
        prev.next = null;
    }

    public static void main(String[] args) {
        FloydsAlgorithm f = new FloydsAlgorithm();
        f.addFirst(1);
        f.addLast(2);
        f.addLast(3);
        f.addLast(4);
        f.addLast(5);
        f.addLast(6);
        f.addLast(7);

        head.next.next.next.next.next.next = head.next.next;

        System.out.println(f.detectcycle());
        f.removecycle();
        f.print();
    }
}

