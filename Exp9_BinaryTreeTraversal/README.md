# Experiment 9: Binary Tree Traversals (DFS and BFS)

## Aim
Write a Java program to parse binary tree representations and perform DFS and BFS traversals.

## Program Description
Parses nested/arrow/`root=` tree inputs into `Node` objects, computes Preorder, Inorder, Postorder (DFS) and Level Order (BFS) traversals, and tracks input frequency in `tree_state.properties`.

## Source Code
- [`src/record/VeerlaNikhilSiddharth.java`](src/record/VeerlaNikhilSiddharth.java)

## Required Dependencies
- Standard JDK (`java.io.*`, `java.util.*`)

## Compilation and Execution
```bash
javac -d bin src/record/VeerlaNikhilSiddharth.java
java -cp bin record.VeerlaNikhilSiddharth
```

## Output
Saved in [`output/output.txt`](output/output.txt):

```text
--- Full Binary Tree ---
Input:
1(2(4,5),3(6,7))

Output:
Enter input: Output: Level Order = 1 2 3 4 5 6 7
-------------------
Name: Veerla Nikhil Siddharth
Reg no: 2117250020503
-------------------

========================================

--- Root Format ---
Input:
root=1, l=2, r=3

Output:
Enter input: Output: Preorder = 1 2 3
-------------------
Name: Veerla Nikhil Siddharth
Reg no: 2117250020503
-------------------
```
