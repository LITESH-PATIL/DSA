package dsa_java.linkedlist;

public class Linkedlist {
    public class Node{
        int data;
        Node next;
        public Node(int data){
            this.data = data;
            this.next = null;
        }
    }

    public Node head;
    public Node tail;
    public static int size;


    // Adding node first in linkedlist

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

    // Adding node last in linkedlist
    public void addLast(int data){
        Node newNode = new Node(data);
        size++;
        if(head == null){
            head = tail = newNode;
            return;
        }

        tail.next = newNode;
        tail = newNode;
    }

    // add in the middle
    public void add(int idx,int data){
        if(head == null){
            addFirst(data);
            return;
        }
        size++;
        Node newNode = new Node(data);
        Node temp = head;
        int i = 0;
        while (i < idx-1) {
            temp = temp.next;
            i++;
        }
        newNode.next = temp.next;
        temp.next = newNode;
    }

    // remove first node
    public int removeFirst(){
        if(size == 0){
            System.out.println("LL is Empty");
            return Integer.MIN_VALUE;
        }
        else if (size == 1) {
            int val = head.data;
            head = tail = null;
            size = 0;
            return val;
        }
        int val = head.data;
        head = head.next;
        size--;
        return val;

    }
    // 
    public int removeLast(){
        if (size == 0) {
            System.out.println("LL is Empty");
            return Integer.MIN_VALUE;
        }
        else if(size == 1){
            int val = head.data;
            head = tail = null;
            size = 0;
            return val;
        }

        Node prev = head;
        for(int i = 0;i < size-2;i++){
            prev = prev.next;
        }
        int val = prev.next.data;
        prev.next = null;
        tail = prev;
        size--;
        return val;
    }
    //Iterative Search
    public int iterativeSearch(int key){
        int i = 0;
        Node temp = head;
        while (temp != null) {
            if(temp.data == key){
                return i;
            }
            temp = temp.next;
            i++;
        }
        return -1;


    }
    //recursive helperfunction
    public int helper(Node head,int key){
        if(head == null){
            return -1;
        }
        if(head.data == key){
            return 0;
        }
        int idx = helper(head.next, key);
        if(idx == -1){
            return -1;
        }

        return idx+1;
    }
    // recursive search 
    public int recSearch(int key){
        return helper(head,key);
    }

    //reverse linkedlist
    public void reverseLL(){
        Node prev = null;
        Node curr = tail = head;
        Node next;

        while (curr != null) {
            next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }
        head = prev;

    }
    // remove nth node from the linkedlist
    public void removeNthNode(int n){
        
    } 
    //print ll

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
    //delete node from last
    public void deleteNthFromEnd(int n){
        int sz = 0;
        Node temp = head;
        while(temp != null){
            temp = temp.next;
            sz++;
        }

        if(sz == n){
            head = head.next;
            size--;
            return;
        }

        int i = 1;
        int iToFind = sz-n; 
        Node prev = head;
        while (i < iToFind) {
            prev = prev.next;
            i++;
        }

        prev.next = prev.next.next;
        size--;
        return;

    }
    //finding mid using turtle and hare 
    public Node findmid(Node head){
        Node slow = head;
        Node fast = head;
        while(fast != null && fast.next != null){
            slow = slow.next;
            fast = fast.next.next;
        }
        
        return slow;
    }
    //check palindrome
    public boolean checkpalindrome(){
        if(head == null || head.next == null){
            return true;
        }
        //calculate mid
        Node midNode = findmid(head);

        //reverese 2nd half
        Node prev = null;
        Node curr = midNode;
        Node next;
        while(curr != null){
            next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }
        Node left = head;
        Node right = prev;

        //check 1st half == 2nd half
        while(right != null){
            if(left.data != right.data){
                return false;
            }
            left = left.next;
            right = right.next;

        }
        return true;

    }

    
    public static void main(String[] args) {
        Linkedlist ll = new Linkedlist();
        ll.print();
        ll.addFirst(2);
        ll.addFirst(1);
        // ll.addLast(5);
        // ll.addLast(6);
        // ll.print();
        // ll.add(2, 3);
        // ll.add(3, 4);

        // ll.print();
        // System.out.println("Size of the Linkedlist: "+size);
        // // ll.removeFirst();
        // // ll.print();
        // // ll.removeFirst();
        // // ll.print();
        // // ll.removeLast();
        // // ll.print();
        // // ll.removeLast();
        // // ll.print();

        
        // System.out.println("Data found at index: "+ll.recSearch(4));
        // // ll.reverseLL();
        // // ll.print();
        // ll.removeNthNode(3);
        // ll.print();
        
        // ll.deleteNthFromEnd(3);
        // ll.print();
        // ll.deleteNthFromEnd(5);
        // ll.print();
        // ll.deleteNthFromEnd(1);
        //ll.print();
        ll.addLast(2);
        // ll.addLast(1);
        ll.print();
        System.out.println(ll.checkpalindrome());

    }
}

