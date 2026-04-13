public class lld2 {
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

    // ----add last------------------------------------
    public void addInLast(int data){
        Node newNode = new Node(data);
        if(head == null){
            head = tail = newNode;
            return;
        }
        newNode.next = head;
        head.prev = newNode;
        head = newNode;
        
    }

    // ----print forward------------------------------------

   public void printForward() {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + " <-> ");
            temp = temp.next;
        }
        System.out.println("NULL");
    }
    
    // ----print backward------------------------------------
   public void printBackward() {
        Node temp = tail;
        while (temp != null) {
            System.out.print(temp.data + " <-> ");
            temp = temp.prev;
        }
        System.out.println("NULL");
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

    //----main method------------------------------------

    public static void main(String[] args) {
        lld2 list = new lld2();
        list.addInLast(1);
        list.addInLast(2); 
        list.addInLast(3);
        list.addInLast(4);
        System.out.println("Forward List:");
        list.printForward();
        System.out.println("Backward List:");
        list.printBackward();

        //My info
        System.out.println("\nName: Syed Muhammad Huzaifa Raza\n"+"Seat number: EB25210006097\n"+"Section A");

    }
    
}
