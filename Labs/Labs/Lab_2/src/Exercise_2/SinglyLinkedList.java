package Exercise_2;

public class SinglyLinkedList {

    private Node head;

    public SinglyLinkedList() {
        head = null;
    }

    // Adds a new node to the end of the list
    public void add(int data) {
        Node newNode = new Node(data);

        if (head == null) {
            head = newNode;
            return;
        }

        Node current = head;
        while (current.next != null) {
            current = current.next;
        }
        current.next = newNode;
    }

    // Displays all elements in the linked list
    public void display() {
        Node current = head;
        while (current != null) {
            System.out.print(current.data + " --> ");
            current = current.next;
        }
        System.out.println("NULL");
    }

    // Deletes the middle node (second middle if the list size is even)
    public void deleteMiddle() {
        // If the list is empty, do nothing
        if (head == null) {
            return;
        }

        // Edge case: if there is only one node, make the list empty
        if (head.next == null) {
            head = null;
            return;
        }

        // Step 1: Count the total number of nodes
        int count = 0;
        Node current = head;
        while (current != null) {
            count++;
            current = current.next;
        }

        // Step 2: Calculate the middle index
        int middleIndex = count / 2;

        // Step 3: Move to the node right before the middle node
        Node previous = head;
        for (int i = 0; i < middleIndex - 1; i++) {
            previous = previous.next;
        }

        // Step 4: Skip the middle node to remove it from the list
        previous.next = previous.next.next;
    }

    public Node getHead() {
        return head;
    }
}