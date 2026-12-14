# Lab 9: Binary Trees

## Exercise 1 - Binary Tree Operations – Height, Subtree Interchange, and Tree Traversals

**Problem Statement:** Write a Java program that implements a binary tree and performs the following operations:

1. Find the height of a binary tree. Write a recursive method that calculates the height of the tree.
2. Interchange all left and right subtrees. Write a recursive method that swaps the left and right child of every node in the tree.
3. Perform tree traversals. Implement the following recursive traversal methods:
   - Preorder: Root → Left → Right
   - Inorder: Left → Root → Right
   - Postorder: Left → Right → Root

Your program must:
- Create a binary search tree by inserting integer values.
- Display the original tree using preorder, inorder, and postorder traversals.
- Calculate and display the height of the original tree.
- Interchange the left and right subtrees of every node.
- Display the modified tree using all three traversal methods.
- Calculate and display the height after interchange.

Important rules:
- Use a recursive approach for all required tree operations.
- Do not use Java's built-in tree libraries.
- Implement your own Node class.
- The height of an empty tree is defined as -1, and the height of a leaf node is 0.
- Interchanging subtrees must be performed at every node, not just at the root.

LAB8_Exercise1/
│── BinaryTreeOperations.java

**Starter Code**:

`BinaryTreeOperations.java`:
```java

import java.util.Scanner;

public class BinaryTreeOperations {

    // Node class
    static class Node {
        int data;
        Node left;
        Node right;

        Node(int data) {
            this.data = data;
            left = null;
            right = null;
        }
    }

    // Insert a value into the Binary Tree.
    public static Node insert(Node root, int value) {

        
    }

    // TODO 1: Find the height of the binary tree.
    public static int height(Node root) {

        // Step 1: Check whether the current node is null.
        // If it is null, return -1.


        // Step 2: Recursively calculate the height
        // of the left subtree.


        // Step 3: Recursively calculate the height
        // of the right subtree.


        // Step 4: Find the maximum of the two heights.


        // Step 5: Add 1 and return the result.

    }

    // TODO 2: Interchange all left and right subtrees.
    public static void interchange(Node root) {

        // Step 1: Check whether the current node is null.
        // If it is null, return.


        // Step 2: Swap the left and right children
        // of the current node.


        // Step 3: Recursively interchange the left subtree.


        // Step 4: Recursively interchange the right subtree.

    }

    // TODO 3: Implement Preorder Traversal.
    // Order: Root -> Left -> Right
    public static void preorder(Node root) {

        // Step 1: Check whether the current node is null.
        // If it is null, return.


        // Step 2: Print the current node.


        // Step 3: Traverse the left subtree.


        // Step 4: Traverse the right subtree.

    }

    // TODO 4: Implement Inorder Traversal.
    // Order: Left -> Root -> Right
    public static void inorder(Node root) {

        // Step 1: Check whether the current node is null.
        // If it is null, return.


        // Step 2: Traverse the left subtree.


        // Step 3: Print the current node.


        // Step 4: Traverse the right subtree.

    }

    // TODO 5: Implement Postorder Traversal.
    // Order: Left -> Right -> Root
    public static void postorder(Node root) {

        // Step 1: Check whether the current node is null.
        // If it is null, return.


        // Step 2: Traverse the left subtree.


        // Step 3: Traverse the right subtree.


        // Step 4: Print the current node.

    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        Node root = null;

        System.out.print("Enter number of nodes: ");
        int n = input.nextInt();

        System.out.println("Enter the node values:");

        for (int i = 0; i < n; i++) {
            int value = input.nextInt();
            root = insert(root, value);
        }

        System.out.println("\n--- Original Tree ---");

        System.out.print("Preorder: ");
        preorder(root);

        System.out.print("\nInorder: ");
        inorder(root);

        System.out.print("\nPostorder: ");
        postorder(root);

        System.out.println("\nHeight: " + height(root));

        // Interchange all left and right subtrees.
        interchange(root);

        System.out.println("\n--- Tree After Interchange ---");

        System.out.print("Preorder: ");
        preorder(root);

        System.out.print("\nInorder: ");
        inorder(root);

        System.out.print("\nPostorder: ");
        postorder(root);

        System.out.println("\nHeight: " + height(root));

        input.close();
    }
}



```

**Expected Output**:
```
---Input---
Enter number of nodes: 7
Enter the node values:
50 30 70 20 40 60 80

--Output--
--- Original Tree ---
Preorder: 50 30 20 40 70 60 80
Inorder: 20 30 40 50 60 70 80
Postorder: 20 40 30 60 80 70 50
Height: 2

--- Tree After Interchange ---
Preorder: 50 70 80 60 30 40 20
Inorder: 80 70 60 50 40 30 20
Postorder: 80 60 70 40 20 30 50
Height: 2

```

---

## Exercise 2: Binary Search Tree – Insertion and Deletion

**Problem statement**: Write a Java program that implements a Binary Search Tree (BST).

Your program must:
1. Read the number of elements from the console.
2. Insert the elements into the BST.
3. Display the tree using inorder and preorder traversals.
4. Delete three nodes:
   - A leaf node. (20)
   - A node with one child. (60)
   - A node with two children. (70)
5. Display the tree after each deletion.

For deleting a node with two children, use the inorder successor, which is the smallest value in the right subtree.

After inserting the elements, the tree will look like this:
          50
        /    \
      30      70
     /  \    /  \
   20   40  60   80
               \
                65


**starter code**
`BinarySearchTree.java`:
```java
static class Node {
    

    Node(int data) {
        
    }
}

```
**STEP 2** Implement insertion
Follow these steps:
1. If the current node is null, create a new node.
2. If the value is smaller than the current node, insert it into the left subtree.
3. If the value is greater, insert it into the right subtree.
4. Return the current node.

**starter code**
`BinarySearchTree.java`:
```java
public static Node insert(Node node, int value) {

    // TODO 1: Check whether node is null.
    // If it is, create a new node.

    // TODO 2: If value is smaller than node.data,
    // recursively insert into the left subtree.

    // TODO 3: If value is greater than node.data,
    // recursively insert into the right subtree.

    // TODO 4: Return node.
}
```
Step 3: Implement findMin()
This method finds the smallest value in a subtree by following the left children.

**starter code**
`BinarySearchTree.java`:
```java
public static Node findMin(Node node) {

    // Continue moving to the left child
    // while a left child exists.

    // Return the smallest node.
}
```
**Step 4:** Implement deletion
There are three cases.

Case 1 – Leaf node
If the node has no children, return null.
Example: Delete 20.
      30                 30
     /  \               /  \
   20   40     ->     NULL  40

Case 2 – Node with one child

If the node has only one child, return that child so its parent can connect directly to it.

Example: Delete 60.
       70                 70
      /  \               /  \
    60   80     ->      65   80
      \
       65   

Case 3 – Node with two children
When finding the successor, there are two possibilities:
- Find the largest value in the left subtree.
- Find the smallest value in the right subtree.

1. Find the smallest value in the right subtree.
2. Copy that value into the node being deleted.
3. Delete the original successor node.
Example: Delete 70.
       70                 80
      /  \               /
    65   80      ->     65

**starter code**
`BinarySearchTree.java`:
```java
public static Node delete(Node node, int value) {

    // TODO 7: If node is null, return null.

    // TODO 8: Search for the value to be deleted
    //  If value is smaller than node.data, recursively delete from the left subtree.
    //  If value is greater than node.data, recursively delete from the right subtree.
    //  Otherwise, the node has been found. value==node.data
    // CASE 1: 
    // Check whether the node has no children(left and right). Then return null
    
    // CASE2: One child
    // If it has no left child, return node.right.
    // If it has no right child, return node.left.

    // CASE 3: Two children
    // Find the smallest node in the right subtree while using findmin() method and assign it as the successor
    //  Copy its value into node.data. (node.data=successor.data)
    // Delete the original successor node from the right subtree while calling recursive delete(node.right, successor.data) method

    // TODO 13: Return root.
}
```
**Step 5:** Implement inorder and Preorder traversal

Inorder traversal visits nodes in this order:
1. Left subtree
2. Root
3. Right subtree
For a BST, this produces the values in ascending order.

Preorder traversal visits nodes in this order:
1. Root
2. Left subtree
3. Right subtree

**starter code**
`BinarySearchTree.java`:
```java
public static void inorder(Node root) {

    // TODO 16: Check whether root is null.

    // TODO 17: Traverse the left subtree.

    // TODO 18: Print root.data.

    // TODO 19: Traverse the right subtree.
}

public static void preorder(Node root) {

    // TODO 20: Check whether root is null.

    // TODO 21: Print root.data.

    // TODO 22: Traverse the left subtree.

    // TODO 23: Traverse the right subtree.
}
```
**starter code**
`BinarySearchTree.java`:
```java
import java.util.Scanner;

public class BinarySearchTree {
    // TODO: Implement Node class
    // TODO: Implement insert()
    // TODO: Implement findMin()
    // TODO: Implement delete()
    // TODO: Implement inorder()
    // TODO: Implement preorder()

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        Node root = null;

        // Read number of elements
        System.out.print("Enter the number of elements: ");
        int n = input.nextInt();

        // Insert elements
        System.out.println("Enter " + n + " elements:");

        for (int i = 0; i < n; i++) {
            int value = input.nextInt();

            // Insert value into the BST.
            root = __________(root, __________);
        }

        // Display initial tree with inorder and preorder
        System.out.println("\nInitial BST:");

        System.out.print("Inorder: ");
        

        System.out.println("\nPreorder: ");
        

        // Case 1: Delete a leaf node (20)
        System.out.print("\n\nEnter a leaf node to delete: ");
        int leafValue = input.nextInt();

        // TODO 25: Delete the leaf node.
        root = __________(root, __________);

        System.out.println("After deleting the leaf node:");
        System.out.print("Inorder: ");
        __________(root);

        // Case 2: Delete a node with one child (60)
        System.out.print("\n\n Enter a node with one child to delete: ");
        int oneChildValue = input.nextInt();

        // Delete the node with one child.
        root = __________(root, __________);

        System.out.println("After deleting the node with one child:");
        System.out.print("Inorder: ");
        __________(root);

        // Case 3: Delete a node with two children (70)
        System.out.print("\n\nEnter a node with two children to delete: ");
        int twoChildrenValue = input.nextInt();

        //Delete the node with two children.
        root = __________(root, __________);

        System.out.println("After deleting the node with two children:");
        System.out.print("Inorder: ");
        __________(root);

        // Display final tree
        System.out.println("\n\n Final BST:");

        System.out.print("Preorder: ");
        __________(root);

        input.close();
    }
}
```


**Expected Output:**
Enter the number of elements: 8
Enter 8 elements:
50 30 70 20 40 60 80 65

Initial BST:
Inorder: 
20 30 40 50 60 65 70 80
Preorder:
50 30 20 40 70 60 65 80

Enter a leaf node to delete: 20
After deleting the leaf node:
Inorder: 30 40 50 60 65 70 80

Enter a node with one child to delete: 60
After deleting the node with one child:
Inorder: 30 40 50 65 70 80

Enter a node with two children to delete: 70
After deleting the node with two children:
Inorder: 30 40 50 65 80

Final BST:
Preorder: 50 30 40 80 65

```

```
---