package Lab_6.Exercise_1;

class Node {
    String data; // Stores the URL of a webpage
    Node next;   // Points to the next node in the stack

    public Node(String data) {
        this.data = data;
        this.next = null;
    }
}