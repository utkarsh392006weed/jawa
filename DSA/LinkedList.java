public class LinkedList {

    public class Node {
        int data;
        Node next;
        public Node(int data){
            this.data = data;
            this.next = null;
        }        
    }

    Node head;

    public void print(){
        Node curr = head;
        while(curr != null){
            System.out.print(curr.data+" -> ");
            curr = curr.next;
        }
        System.out.println("null");
    }

    public void insert_begin(int x){
        Node node = new Node(x);
        if(head == null){
            head = node;
            return;
        }
        node.next = head;
        head = node;
    }

    public void insert_end(int x){
        Node node = new Node(x);
        if(head == null){
            head = node;
            return;
        }

        Node curr = head;
        while (curr.next != null){
            curr = curr.next;
        }
        curr.next = node;
    }

    public void insert(int data,int index){
        Node node = new Node(data);
        if(index == 0){
            node.next = head;
            head = node;
            return;
        }
        Node curr = head;
        int i=0;
        while(i < index-1 && curr != null ){
            curr = curr.next;
            i++;
        }
        if(curr == null){
            System.out.println("Error: NullPointerException");
            return ;
        }
        node.next = curr.next;
        curr.next = node;
    }

    public void remove_begin(){
        if(head == null){
            return ;
        }
        else if(head.next == null){
            head = null;
            return ;
        }
        head = head.next;
        return ;
    }

    public void remove_last(){
        if(head == null){
            return ;
        }
        if(head.next == null){
            head = null;
            return ;
        }
        Node curr = head;
        while(curr.next.next != null){
            curr = curr.next;
        }
        curr.next = null;
    }

    public void remove(int index){
        Node curr = head;
        if(index == 0){
            remove_begin();
            return;
        }

        int i=0;
        while(curr != null && i < index-1){
            curr = curr.next;
            i++;
        }
        if(curr == null){
            System.out.println("Error: NullPointerException");
            return;
        }
        curr.next = curr.next.next;

    }

    public int search(int x) {
        Node curr = head;
        int i=0;
        while(curr != null){
            if(curr.data == x){
                return i;
            }
            curr = curr.next;
            i++;
        }
        return -1;
    }

    public int size(){
        Node curr = head;
        int i = 0;
        while(curr != null){
            curr = curr.next;
            i++;
        }
        return i;
    }

    public void reverse(){
        Node curr = head;
        Node prev = null;
        Node next;
        while(curr != null) {
            next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }
        head = prev;
    }

    public int find_mid(){
        Node slow = head;
        Node fast = head;
        while(fast != null && fast.next != null){
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow.data;
    }

     public int find_nth(int pos){
        Node curr = head;
        int i=1;
        while(curr != null && i<pos){
            curr = curr.next;
            i++;
        }
        if(curr == null){
            System.out.println("Error");
            return Integer.MIN_VALUE;
        }
        int val = curr.data;
        return val;
    }

    public int nthfromlast(int pos){
        Node first = head;
        Node second = head;
        for(int i=0;i<pos;i++){
            if(first == null){
                System.out.println("Linkedlist is shorter than "+pos+" nodes.");
                return Integer.MIN_VALUE;
            }
            first = first.next;
        }

        while(first != null){
            first = first.next;
            second = second.next;
        }
        return second.data;
    }

    public void make_cycle(){
        Node curr = head;
        while(curr.next != null){
            curr = curr.next;
        }
        curr.next = head;
    }

    public void detect_cycle(){
        Node fast = head;
        Node slow = head;
        while(fast != null && fast.next != null){
            fast = fast.next.next;
            slow = slow.next;
            if(fast == slow){
                break;
            }
        }
        if(slow != fast){
            return;
        }
        slow = head;
        while(fast != slow){
            slow = slow.next;
            fast = fast.next;
        }
        while (fast.next != slow) {
            fast = fast.next;
        }
        fast.next = null;        
    }

    public static void main(String[] args) {
        LinkedList list = new LinkedList();
        list.insert_begin(3);
        list.insert_begin(2);
        list.insert_begin(1);
        
        list.insert_end(4);
        list.insert_end(5);
        list.insert_end(6);

        list.insert(7, 6);
        list.insert(0, 0);

        // list.remove_begin();
 
        // list.remove_last();
        
        // list.remove(5);

        // System.out.println(list.search(4));

        // list.reverse();

        // System.out.println(list.size());

        // System.out.println(list.find_mid());

        // System.out.println(list.find_nth(6));

        // System.out.println(list.nthfromlast(1));
        
        // list.make_cycle();

        // list.detect_cycle();

        

        list.print();
    }
}