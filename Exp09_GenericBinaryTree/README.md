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

### Test Case 1: Built-in Integer Binary Tree (1..7)

- **Input:** `1`
- **Expected Output:** Preorder: 1 2 4 5 3 6 7; Inorder: 4 2 5 1 6 3 7; Postorder: 4 5 2 6 7 3 1; BFS: 1 2 3 4 5 6 7
- **Status:** PASS

**Actual Output:**
```text
1. Integer Binary Tree (1..7)
2. Custom Level-Order String Tree (use 'null' for empty child)
3. Empty Tree
Enter choice: Preorder   : 1 2 4 5 3 6 7 
Inorder    : 4 2 5 1 6 3 7 
Postorder  : 4 5 2 6 7 3 1 
Level Order: 1 2 3 4 5 6 7 
-------------------
Name: Veerla Nikhil Siddharth
Reg no: 2117250020503
-------------------
```

### Test Case 2: Custom String Binary Tree (A B C D E null F)

- **Input:** `2 | A B C D E null F`
- **Expected Output:** Preorder: A B D E C F; Inorder: D B E A C F; Postorder: D E B F C A; BFS: A B C D E F
- **Status:** PASS

**Actual Output:**
```text
1. Integer Binary Tree (1..7)
2. Custom Level-Order String Tree (use 'null' for empty child)
3. Empty Tree
Enter choice: Enter space-separated nodes: Preorder   : A B D E C F 
Inorder    : D B E A C F 
Postorder  : D E B F C A 
Level Order: A B C D E F 
-------------------
Name: Veerla Nikhil Siddharth
Reg no: 2117250020503
-------------------
```

### Test Case 3: Complete String Tree (P Q R S T U V)

- **Input:** `2 | P Q R S T U V`
- **Expected Output:** All 4 traversals of 7-node String tree
- **Status:** PASS

**Actual Output:**
```text
1. Integer Binary Tree (1..7)
2. Custom Level-Order String Tree (use 'null' for empty child)
3. Empty Tree
Enter choice: Enter space-separated nodes: Preorder   : P Q S T R U V 
Inorder    : S Q T P U R V 
Postorder  : S T Q U V R P 
Level Order: P Q R S T U V 
-------------------
Name: Veerla Nikhil Siddharth
Reg no: 2117250020503
-------------------
```

### Test Case 4: Left-skewed tree (10 20 null 30)

- **Input:** `2 | 10 20 null 30`
- **Expected Output:** Preorder: 10 20 30; Inorder: 30 20 10; Postorder: 30 20 10; BFS: 10 20 30
- **Status:** PASS

**Actual Output:**
```text
1. Integer Binary Tree (1..7)
2. Custom Level-Order String Tree (use 'null' for empty child)
3. Empty Tree
Enter choice: Enter space-separated nodes: Preorder   : 10 20 30 
Inorder    : 30 20 10 
Postorder  : 30 20 10 
Level Order: 10 20 30 
-------------------
Name: Veerla Nikhil Siddharth
Reg no: 2117250020503
-------------------
```

### Test Case 5: Right-skewed tree (10 null 20 null 30)

- **Input:** `2 | 10 null 20 null 30`
- **Expected Output:** Preorder: 10 20 30; Inorder: 10 20 30; Postorder: 30 20 10; BFS: 10 20 30
- **Status:** PASS

**Actual Output:**
```text
1. Integer Binary Tree (1..7)
2. Custom Level-Order String Tree (use 'null' for empty child)
3. Empty Tree
Enter choice: Enter space-separated nodes: Preorder   : 10 20 30 
Inorder    : 10 20 30 
Postorder  : 30 20 10 
Level Order: 10 20 30 
-------------------
Name: Veerla Nikhil Siddharth
Reg no: 2117250020503
-------------------
```

### Test Case 6: Single-node boundary (Root)

- **Input:** `2 | Root`
- **Expected Output:** All 4 traversals print Root
- **Status:** PASS

**Actual Output:**
```text
1. Integer Binary Tree (1..7)
2. Custom Level-Order String Tree (use 'null' for empty child)
3. Empty Tree
Enter choice: Enter space-separated nodes: Preorder   : Root 
Inorder    : Root 
Postorder  : Root 
Level Order: Root 
-------------------
Name: Veerla Nikhil Siddharth
Reg no: 2117250020503
-------------------
```

### Test Case 7: Explicit null root string (null)

- **Input:** `2 | null`
- **Expected Output:** Tree is empty
- **Status:** PASS

**Actual Output:**
```text
1. Integer Binary Tree (1..7)
2. Custom Level-Order String Tree (use 'null' for empty child)
3. Empty Tree
Enter choice: Enter space-separated nodes: Tree is empty
-------------------
Name: Veerla Nikhil Siddharth
Reg no: 2117250020503
-------------------
```

### Test Case 8: Blank custom tree input boundary

- **Input:** `2`
- **Expected Output:** Tree is empty
- **Status:** PASS

**Actual Output:**
```text
1. Integer Binary Tree (1..7)
2. Custom Level-Order String Tree (use 'null' for empty child)
3. Empty Tree
Enter choice: Enter space-separated nodes: Tree is empty
-------------------
Name: Veerla Nikhil Siddharth
Reg no: 2117250020503
-------------------
```

### Test Case 9: Empty Integer tree option (3)

- **Input:** `3`
- **Expected Output:** Tree is empty
- **Status:** PASS

**Actual Output:**
```text
1. Integer Binary Tree (1..7)
2. Custom Level-Order String Tree (use 'null' for empty child)
3. Empty Tree
Enter choice: Tree is empty
-------------------
Name: Veerla Nikhil Siddharth
Reg no: 2117250020503
-------------------
```

### Test Case 10: Invalid menu choice (9)

- **Input:** `9`
- **Expected Output:** Invalid choice
- **Status:** PASS

**Actual Output:**
```text
1. Integer Binary Tree (1..7)
2. Custom Level-Order String Tree (use 'null' for empty child)
3. Empty Tree
Enter choice: Invalid choice
-------------------
Name: Veerla Nikhil Siddharth
Reg no: 2117250020503
-------------------
```

## How to Run

```bash
javac -d bin src/record/VeerlaNikhilSiddharth.java
java -cp bin record.VeerlaNikhilSiddharth
```
