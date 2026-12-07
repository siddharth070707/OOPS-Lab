# Exp 09 - Generic binary tree (Node<T>) with DFS and BFS

## Program

```java
// Name: Veerla Nikhil Siddharth
// Reg no: 2117250020503

package record;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

class Node<T> {
    T data;
    Node<T> left, right;

    Node(T data) {
        this.data = data;
    }
}

public class VeerlaNikhilSiddharth {

    static <T> void preorder(Node<T> node) {
        if (node == null) return;
        System.out.print(node.data + " ");
        preorder(node.left);
        preorder(node.right);
    }

    static <T> void inorder(Node<T> node) {
        if (node == null) return;
        inorder(node.left);
        System.out.print(node.data + " ");
        inorder(node.right);
    }

    static <T> void postorder(Node<T> node) {
        if (node == null) return;
        postorder(node.left);
        postorder(node.right);
        System.out.print(node.data + " ");
    }

    static <T> void bfs(Node<T> root) {
        if (root == null) {
            System.out.print("Tree is empty");
            return;
        }
        Queue<Node<T>> queue = new LinkedList<>();
        queue.add(root);
        while (!queue.isEmpty()) {
            Node<T> current = queue.poll();
            System.out.print(current.data + " ");
            if (current.left != null) queue.add(current.left);
            if (current.right != null) queue.add(current.right);
        }
    }

    static <T> void printTraversals(Node<T> root) {
        if (root == null) {
            System.out.println("Tree is empty");
            return;
        }
        System.out.print("Preorder   : "); preorder(root); System.out.println();
        System.out.print("Inorder    : "); inorder(root); System.out.println();
        System.out.print("Postorder  : "); postorder(root); System.out.println();
        System.out.print("Level Order: "); bfs(root); System.out.println();
    }

    static Node<String> buildFromLevelOrder(String[] tokens) {
        if (tokens.length == 0 || tokens[0].equalsIgnoreCase("null") || tokens[0].isEmpty()) {
            return null;
        }
        Node<String> root = new Node<>(tokens[0]);
        Queue<Node<String>> queue = new LinkedList<>();
        queue.add(root);
        int i = 1;
        while (!queue.isEmpty() && i < tokens.length) {
            Node<String> cur = queue.poll();
            if (i < tokens.length && !tokens[i].equalsIgnoreCase("null")) {
                cur.left = new Node<>(tokens[i]);
                queue.add(cur.left);
            }
            i++;
            if (i < tokens.length && !tokens[i].equalsIgnoreCase("null")) {
                cur.right = new Node<>(tokens[i]);
                queue.add(cur.right);
            }
            i++;
        }
        return root;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("1. Integer Binary Tree (1..7)");
        System.out.println("2. Custom Level-Order String Tree (use 'null' for empty child)");
        System.out.println("3. Empty Tree");
        System.out.print("Enter choice: ");
        int choice = sc.nextInt();
        sc.nextLine();

        if (choice == 1) {
            Node<Integer> root = new Node<>(1);
            root.left = new Node<>(2);
            root.right = new Node<>(3);
            root.left.left = new Node<>(4);
            root.left.right = new Node<>(5);
            root.right.left = new Node<>(6);
            root.right.right = new Node<>(7);
            printTraversals(root);
        } else if (choice == 2) {
            System.out.print("Enter space-separated nodes: ");
            String line = sc.nextLine().trim();
            Node<String> root = line.isEmpty() ? null : buildFromLevelOrder(line.split("\\s+"));
            printTraversals(root);
        } else if (choice == 3) {
            Node<Integer> empty = null;
            printTraversals(empty);
        } else {
            System.out.println("Invalid choice");
        }

        System.out.println("-------------------");
        System.out.println("Name: Veerla Nikhil Siddharth");
        System.out.println("Reg no: 2117250020503");
        System.out.println("-------------------");
        sc.close();
    }
}
```

## Output

### Output 1

![Output 1](output/1.png)

### Output 2

![Output 2](output/2.png)

### Output 3

![Output 3](output/3.png)

### Output 4

![Output 4](output/4.png)

### Output 5

![Output 5](output/5.png)

### Output 6

![Output 6](output/6.png)

### Output 7

![Output 7](output/7.png)

### Output 8

![Output 8](output/8.png)

### Output 9

![Output 9](output/9.png)

### Output 10

![Output 10](output/10.png)
