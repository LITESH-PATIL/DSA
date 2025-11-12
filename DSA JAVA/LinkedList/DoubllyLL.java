package dsa_java.linkedlist;

public class DoubllyLL {
    public class Node{
        int data;
        Node next;
        Node prev;

        public Node(int data) {
            this.data = data;
            this.next = null;
            this.prev = null;
        }
    }
    public static int size;
    public static Node head;
    public static Node tail;

    public void addfirst(int data){
        Node newnode = new Node(data);
        if(head == null){
            head = tail = newnode;
            size++;
            return;
        }
        newnode.next = head;
        // newnode.prev = null;
        head.prev = newnode;
        head = newnode;
        size++;
    }

    public int removefirst(){
        if(head == null){
            System.out.println("Empty");
            return Integer.MIN_VALUE;
        }
        if(size == 1){
            int val = head.data;
            head = tail = null;
            size--;
            return val;
        }
        int val = head.data;
        head = head.next;
        head.prev = null;
        size--;
        return val;

    }

    public void addLast(int data){
        Node newnode = new Node(data);
        if (head == null) {
            addfirst(data);
            return;

        }
        tail.next = newnode;
        newnode.prev = tail;
        tail = newnode;
        size++;

    }

    public int removelast(){

        if(head == null){
            System.out.println("Empty");
            return Integer.MIN_VALUE;
        }
        Node temp = tail.prev;
        int val = tail.data;
        temp.next = null;
        tail = temp;
        size--;
        return val;
    }

    // reverse dll
    public void reverse(){
        Node curr = head;
        Node prev = null;
        Node next;

        while (curr != null) {
            next = curr.next;
            curr.next = prev;
            curr.prev = next;

            prev = curr;
            curr = next;
        }

        head = prev;
    }
    public void print(){
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data+"->");
            temp = temp.next;
        }
        System.out.println("null");
    }
    
    public static void main(String args[]){
        DoubllyLL dll = new DoubllyLL();
        dll.addfirst(5);
        dll.addfirst(4);
        dll.addfirst(3);
        dll.addfirst(2);
        dll.addfirst(1);
        dll.addLast(6);

        dll.print();
        // dll.removefirst();
        // dll.removelast();
        // dll.print();
        dll.reverse();
        dll.print();
    }

}

