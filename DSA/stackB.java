// public class stackB {
//     public static class Node{
//         int data;
//         Node next;
//         Node(int data){
//             this.data = data;
//             this.next = null;
//         }
//     }

//     public static class stack {
//         Node head = null;

//         public boolean isEmpty(){
//             return head == null;
//         }

//         public void push(int data){
//             Node node = new Node(data);
//             node.next = head;
//             head = node;
//         }

//         public int pop(){
//             if(isEmpty()){
//                 System.out.println("Stack is empty");
//                 return -1;
//             }
//             int val = head.data;
//             head = head.next;
//             return val;
//         }

//         public int peek(){
//             if(isEmpty())return -1;
//             return head.data;
//         }

//         public void display(){
//             Node curr = head;
//             while(curr != null){
//                 System.out.printf("| %2d |\n",curr.data);
//                 curr = curr.next;
//             }
//             System.out.println("------");
//         }
//     }

//     public static void main(String[] args) {
//         stack s = new stack();
//         System.out.println(s.isEmpty());
//         s.push(14);
//         s.push(3);
//         s.push(22);
//         s.push(10);
//         s.push(17);
//         s.push(6);
//         s.push(9);
//         s.push(4);
//         // s.display(); 

//         s.pop();
//         System.out.println(s.peek());
//         System.out.println(s.isEmpty());
//         s.display();
//     }
// }

/* Stack Questions :- */

import java.util.*;

// public class stackB {
//     // 1. Push at the bottom 
//     public static void push_bottom(Stack<Integer> s, int data){
//         if(s.isEmpty()){
//             s.push(data);
//             return;
//         }
//         int top = s.pop();
//         push_bottom(s, data);
//         s.push(top);
//     }

//     // 2. Reverse the stack
//     public static void reverse(Stack<Integer> s){
//         if(s.isEmpty()){
//             return;
//         }
//         int top = s.pop();
//         reverse(s);
//         push_bottom(s, top);
//     }

//     public static void main(String[] args) {
//         Stack<Integer> s = new Stack<>();
//         s.push(3);
//         s.push(2);
//         s.push(1);

//         push_bottom(s,4);

//         reverse(s);
//         while(!s.isEmpty()){
//             System.out.print(s.pop()+" ");
//         }
//     }    
// }

// Bracket Evaluation :-

public class stackB {
    public static boolean validParenthesis(String str) {
        Stack<Character> s = new Stack<>();
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            if (ch == '(' || ch == '{' || ch == '[') {
                s.push(ch);
            } else {
                if (s.isEmpty()) {
                    return false;
                }
                if (s.peek() == '(' && ch == ')' ||
                        s.peek() == '{' && ch == '}' ||
                        s.peek() == '[' && ch == ']') {
                    s.pop();
                } else {
                    return false;
                }
            }
        }
        if (s.isEmpty()) {
            return true;
        } else {
            return false;
        }
    }

    public static void main(String[] args) {
        String str = "{([]{})[]}";
        System.out.println(validParenthesis(str));
    }
}
