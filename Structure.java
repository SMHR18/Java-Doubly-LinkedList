public class lld1 {
    Node head;
    Node tail;

    static class Node {
        int data;
        Node prev;
        Node next;

        Node(int data){
            this.data = data;
            this.prev = null;
            this.next = null;
}
}

    // ----add firsts------------------------------------
    public void addFirst(int data){
        Node newNode = new Node(data);
        if(head == null){
            head = tail = newNode;
            return;
        }
        newNode.next = head;
        head.prev = newNode;
        head = newNode;
    }

    // ----add last------------------------------------

    public void addLast(int data){
        Node newNode = new Node(data);
        if(head == null){
            head = tail = newNode;
            return;
        }
        tail.next = newNode;
        newNode.prev = tail;
        tail = newNode;
    }

    // ----add in specific position------------------------------------

    public void addInPosition(int data, int pos){
        Node newNode = new Node(data);
        if(pos == 1){
            addFirst(data);
            return;
        }
        Node currNode = head;
        for(int i=1; i<pos-1; i++){
            currNode = currNode.next;
        }
        newNode.next = currNode.next;
        if(currNode.next != null){
            currNode.next.prev = newNode;
        }
        currNode.next = newNode;
        newNode.prev = currNode;
    }

    // ----delete first------------------------------------
    public void deleteFirst(){
        if(head == null){
            System.out.println("List is empty");
            return;
        }
        if(head == tail){
            head = tail = null;
            return;
        }
        head = head.next;
        head.prev = null;
    }

    // ----delete last------------------------------------
    public void deleteLast(){
        if(head == null){
            System.out.println("List is empty");
            return;
        }
        if(head == tail){
            head = tail = null;
            return;
        }
        tail = tail.prev;
        tail.next = null;
    }

    // ----delete in specific position------------------------------------
    public void deleteInPosition(int pos){
        if(head == null){
            System.out.println("List is empty");
            return;
        }
        if(pos == 1){
            deleteFirst();
            return;
        }
        Node currNode = head;
        for(int i=1; i<pos; i++){
            currNode = currNode.next;
        }
        if(currNode.next != null){
            currNode.next.prev = currNode.prev;
        }
        if(currNode.prev != null){
            currNode.prev.next = currNode.next;
        }
    }

    // ----delete by value------------------------------------
    public void deleteByValue(int key){
        if(head == null){
            System.out.println("List is empty");
            return;
        }
        Node currNode = head;
        while(currNode != null){
            if(currNode.data == key){
                if(currNode == head){
                    deleteFirst();
                } else if(currNode == tail){
                    deleteLast();
                } else {
                    currNode.prev.next = currNode.next;
                    currNode.next.prev = currNode.prev;
                }
                return;
            }
            currNode = currNode.next;
        }
        System.out.println("Value not found in the list");
    }

    //searching------------------------------------
    public boolean search(int key){
        Node currNode = head;
        while(currNode != null){
            if(currNode.data == key){
                return true;
            }
            currNode = currNode.next;
        }
        return false;
    }

    // ----Length Calculation------------------------------------
    public int length(){
        int count = 0;
        Node currNode = head;
        while(currNode != null){
            count++;
            currNode = currNode.next;
        }
        return count;
    }

    // ----Print List------------------------------------
    public void printlist(){
        if(head == null){
            System.out.println("List is empty");
            return;
        }
        Node currNode = head;
        while(currNode != null){
            System.out.print(currNode.data + "->" );
            currNode = currNode.next;
        }

        System.out.println("Null");

    }

    // ----delete entire list------------------------------------
    public void deleteList(){
        head = tail = null;
    }

    //----main method------------------------------------

    public static void main(String[] args) {
        lld1 list = new lld1();
        list.addLast(1);
        list.addLast(2);
        list.addLast(3);
        list.addFirst(5);
        list.addInPosition(15, 3);
        System.out.println("List after adding elements:");
        list.printlist();

        list.deleteFirst();
        System.out.println("List after deleting first element:");
        list.printlist();

        list.deleteLast();
        System.out.println("List after deleting last element:");
        list.printlist();

        list.deleteInPosition(2);
        System.out.println("List after deleting element at position 2:");
        list.printlist();

        list.deleteByValue(15);
        System.out.println("List after deleting element with value 15:");
        list.printlist();

        System.out.println("Length of the list: " + list.length());

        System.out.println("Searching for 20: " + list.search(2));
        System.out.println("Searching for 100: " + list.search(100));

        list.deleteList();
        System.out.println("List after deleting entire list:");
        list.printlist();

        //My info
        System.out.println("\nName: Syed Muhammad Huzaifa Raza\n"+"Seat number: EB25210006097\n"+"Section A");

    }
}   

