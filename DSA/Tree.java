import java.util.*;
// import java.util.LinkedList;
class Node {
    int data;
    Node left, right;

    Node(int data) {
        this.data = data;
        this.left = this.right = null;
    }
}

public class Tree {
    Node root;

    public Node insert(Node root, int data) {
        if (root == null) {
            return new Node(data);
        } else if (data < root.data) {
            root.left = insert(root.left, data);
        } else {
            root.right = insert(root.right, data);
        }
        return root;
    }

    public void inorder(Node root) {
        if (root != null) {
            inorder(root.left);
            System.out.print(root.data + " ");
            inorder(root.right);
        }
    }

    public void postorder(Node root) {
        if (root != null) {
            postorder(root.left);
            System.out.print(root.data + " ");
            postorder(root.right);
        }
    }

    public void preorder(Node root) {
        if (root != null) {
            preorder(root.left);
            System.out.print(root.data + " ");
            preorder(root.right);
        }
    }

    public void Levelorder(Node root) {
        if(root == null) return;
        Queue<Node> q = new ArrayDeque<>();
        q.add(root);
        while(!q.isEmpty()){
            int count = q.size();
            for(int i=0;i<count;i++){
                Node curr = q.poll();
                System.out.print(curr.data+" ");
                if(curr.left != null){
                    q.add(curr.left);
                }
                if(curr.right != null){
                    q.add(curr.right);
                }
            }
            System.out.println();
        }
    }

    public int height(Node root) {
        if(root == null){
            return 0;
        }
        return Math.max(height(root.left),height(root.right))+1;
    }

    public int sum(Node root) {
        if(root == null){
            return 0;
        }
        return root.data + sum(root.left) + sum(root.right);
    }

    public int size(Node root) {
        if(root == null){
            return 0;
        }
        return size(root.left)+size(root.right)+1;
    }

    public void print_leaves(Node root) { //based on inorder logic
        if (root != null) {
            print_leaves(root.left);
            if (root.left == null && root.right == null) {
                System.out.print(root.data + " ");
            }
            print_leaves(root.right);
        }
    }

    public void left_sub_tree(Node root) {
        if(root != null) {
            left_sub_tree(root.left);
            System.out.print(root.data+" ");
            left_sub_tree(root.right);
        }
    }

    public void nth_from_root(Node root,int k) {
        if(root == null) return;
        if(k == 0){
            System.out.print(root.data+" ");
        }
        else {
            nth_from_root(root.left, k-1);
            nth_from_root(root.right, k-1);
        }
    }

    

    public static void main(String[] args) {
        Tree tree = new Tree();
        int[] arr = { 40, 20, 60, 10, 30, 50, 70, 5, 15 };

        for (Integer i : arr) {
            tree.root = tree.insert(tree.root, i);
        }
        tree.inorder(tree.root);
        System.out.println();
        tree.Levelorder(tree.root);

        System.out.println("\nHeight : " + tree.height(tree.root));

        System.out.println("Sum: "+tree.size(tree.root));

        System.out.println("Sum : " + tree.sum(tree.root));

        // tree.print_leaves(tree.root);

        // tree.left_sub_tree(tree.root.left);

        // tree.nth_from_root(tree.root, 2);
    }
}