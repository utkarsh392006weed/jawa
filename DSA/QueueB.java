public class QueueB {

    public static class Node {
        int data;
        Node next;
        Node(int data){
            this.data = data;
            next = null;
        }
    }

    public static class Queue {
        Node head;
        Node tail;

        public boolean isEmpty(){
            return head==null;
        }

        public void Enqueue(int data){
            Node node = new Node(data);
            if(head == null){
                head = tail = node;
            }
            tail.next = node;
            tail = node;
        }

        public int Dequeue(){
            if(isEmpty()){
                System.out.println("Queue is empty");
                return Integer.MIN_VALUE;
            }
            int val = head.data;
            if(head == tail){
                head = tail = null;
            }
            else{
                head = head.next;
            }
            return val;
        }

        public void peek(){
            if(isEmpty()){
                System.out.println("Queue is Empty");
                return;
            }
            System.out.println(head.data);
        }

        public void display(){
            Node curr = head;
            while(curr != null){
                System.out.print(curr.data+" ");
                curr = curr.next;
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        Queue q = new Queue();
        q.Enqueue(0);
        q.Enqueue(1);
        q.Enqueue(2);
        q.Enqueue(3);
        q.Enqueue(4);

        q.display();

        q.Dequeue();
        q.Dequeue();

        q.peek();

        System.out.println(q.isEmpty());

        q.display();
    }
}
