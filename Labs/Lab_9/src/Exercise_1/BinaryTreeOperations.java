package Exercise_1;

import java.util.Scanner;

public class BinaryTreeOperations {

    // Node class for the binary tree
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

    // Inserts a value into the binary search tree recursively
    public static Node insert(Node root, int value) {
        if (root == null) {
            return new Node(value);
        }

        if (value < root.data) {
            root.left = insert(root.left, value);
        } else if (value > root.data) {
            root.right = insert(root.right, value);
        }

        return root;
    }

    // Calculates the height of the tree (empty tree = -1, leaf = 0)
    public static int height(Node root) {
        if (root == null) {
            return -1;
        }

        int leftHeight = height(root.left);
        int rightHeight = height(root.right);

        return Math.max(leftHeight, rightHeight) + 1;
    }

    // Swaps left and right subtrees at every node recursively
    public static void interchange(Node root) {
        if (root == null) {
            return;
        }

        // Swap left and right children of the current node
        Node temp = root.left;
        root.left = root.right;
        root.right = temp;

        // Repeat for both subtrees
        interchange(root.left);
        interchange(root.right);
    }

    // Preorder traversal: Root -> Left -> Right
    public static void preorder(Node root) {
        if (root == null) {
            return;
        }

        System.out.print(root.data + " ");
        preorder(root.left);
        preorder(root.right);
    }

    // Inorder traversal: Left -> Root -> Right
    public static void inorder(Node root) {
        if (root == null) {
            return;
        }

        inorder(root.left);
        System.out.print(root.data + " ");
        inorder(root.right);
    }

    // Postorder traversal: Left -> Right -> Root
    public static void postorder(Node root) {
        if (root == null) {
            return;
        }

        postorder(root.left);
        postorder(root.right);
        System.out.print(root.data + " ");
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

        // Interchange all left and right subtrees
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