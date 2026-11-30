package Lab_7.Exercise_2;

public class StudentDoublyList {

    class Node {
        Student data;
        Node next;
        Node prev;

        Node(Student data) {
            this.data = data;
        }
    }

    Node head;
    Node tail;

    // Inserts a new student at the end of the doubly linked list.
    public void insertEnd(Student student) {
        Node newNode = new Node(student);

        // If the list is empty, the new node becomes both head and tail.
        if (head == null) {
            head = newNode;
            tail = newNode;
        } else {
            // Connect the new node after the current tail and update tail.
            tail.next = newNode;
            newNode.prev = tail;
            tail = newNode;
        }
    }

    // Searches for a student by studentId and returns the Student object.
    public Student search(int studentId) {
        Node current = head;

        while (current != null) {
            if (current.data.studentId == studentId) {
                return current.data;
            }
            current = current.next;
        }

        return null;
    }

    // Updates a student's grade using their studentId.
    public boolean updateGrade(int studentId, int newGrade) {
        Student student = search(studentId);

        if (student != null) {
            student.grade = newGrade;
            return true;
        }

        return false;
    }

    // Deletes a student node from the list using their studentId.
    public boolean delete(int studentId) {
        Node current = head;

        // Traverse the list to find the target node.
        while (current != null && current.data.studentId != studentId) {
            current = current.next;
        }

        // If the student is not found, return false.
        if (current == null) {
            return false;
        }

        // Update the previous link or head if the node is at the beginning.
        if (current == head) {
            head = current.next;
        } else {
            current.prev.next = current.next;
        }

        // Update the next link or tail if the node is at the end.
        if (current == tail) {
            tail = current.prev;
        } else {
            current.next.prev = current.prev;
        }

        return true;
    }

    // Displays all student records from head to tail.
    public void displayForward() {
        Node current = head;

        System.out.println("\nStudent Records (Forward):");

        while (current != null) {
            System.out.println(current.data);
            current = current.next;
        }
    }

    // Sorts the student records by grade in ascending order using Selection Sort.
    public void selectionSort() {
        Node current = head;

        while (current != null) {
            Node minNode = current;
            Node runner = current.next;

            // Find the node with the smallest grade in the unsorted part.
            while (runner != null) {
                if (runner.data.grade < minNode.data.grade) {
                    minNode = runner;
                }
                runner = runner.next;
            }

            // Swap the Student objects between current and minNode.
            if (minNode != current) {
                Student temp = current.data;
                current.data = minNode.data;
                minNode.data = temp;
            }

            current = current.next;
        }
    }

    // Sorts the student records by grade in ascending order using Insertion Sort.
    public void insertionSort() {
        if (head == null || head.next == null) {
            return;
        }

        Node current = head.next;

        while (current != null) {
            Node walker = current;

            // Move the current student backward until it is in the correct position.
            while (walker.prev != null && walker.data.grade < walker.prev.data.grade) {
                Student temp = walker.data;
                walker.data = walker.prev.data;
                walker.prev.data = temp;

                walker = walker.prev;
            }

            current = current.next;
        }
    }
}