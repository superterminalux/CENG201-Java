# Lab 7: Recursive Algortihms and Sorting Algortihms

## Exercise 1 - Reverse a Queue Using Two Queues and Recursion

**Problem Statement:** Implement a Java program that reverses the elements of a queue using:
- Queue 1: Original queue.
- Queue 2: Temporary queue.
- Recursion: To reverse the order of elements.
Both queues must be implemented using a singly linked list.

Your program should:
1. Create an original queue containing integer values.
2. Display the original queue.
3. Reverse the queue using a recursive method and two queues.
4. Display the reversed queue.


LAB7_Exercise1/
│── Node.java
│── Queue.java
│── Node.java



**Starter Code**:

`Node.java`:
```java

public class Node {
    int data;
    Node next;

    public Node(int data) {
        this.data = data;
        this.next = null;
    }
}


```

`Queue.java`:
```java

public class Queue {
    private Node front;
    private Node rear;

    public Queue() {
        front = null;
        rear = null;
    }

    // Step 1: Implement enqueue().
    // Add a new node at the rear of the queue.
    public void enqueue(int value) {

    }

    // Step 2: Implement dequeue().
    // Remove and return the front element.
    public int dequeue() {

    }

    // Step 3: Implement isEmpty().
    public boolean isEmpty() {

    }

    public void display() {
        if (isEmpty()) {
            System.out.println("Empty");
            return;
        }

        Node current = front;

        while (current != null) {
            System.out.print(current.data);

            if (current.next != null) {
                System.out.print(" -> ");
            }

            current = current.next;
        }

        System.out.println();
    }
}

```

**Starter Code**:
`ReverseQueueDemo.java`:
```java

public class ReverseQueueDemo {

    // Step 5: Implement the recursive method.
    public static void reverseQueue(Queue queue1, Queue queue2) {

        // Base case:
        // If queue1 is empty, stop recursion.


        // Remove the front element from queue1.


        // Recursive call:
        // Process the remaining elements.


        // After recursion returns,
        // insert the removed element into queue2.

    }

    public static void main(String[] args) {

        Queue queue1 = new Queue();
        Queue queue2 = new Queue();

        // Step 6: Insert values into queue1.
        queue1.enqueue(10);
        queue1.enqueue(20);
        queue1.enqueue(30);
        queue1.enqueue(40);
        queue1.enqueue(50);

        System.out.println("Original Queue:");
        queue1.display();

        // Step 7: Call the recursive method.
        reverseQueue(queue1, queue2);

        System.out.println("\nReversed Queue:");
        queue2.display();
    }
}

```

**Expected Output**:
```
Original Queue:
10 -> 20 -> 30 -> 40 -> 50

Reversed Queue:
50 -> 40 -> 30 -> 20 -> 10

```
QUESTIONS: 
1. What would happen if we placed queue2.enqueue(value) before the recursive call?

2. What is the time complexity?


---

## Exercise 2: Student Assignment Management System - revised

**Problem statement**: A university wants to develop a Student Assignment Management System to manage students who submit assignments and wait for their assignments to be graded.

The system should use two data structures:
1. Queue: Stores students waiting to be graded. Students must be graded in the order in which they submitted their assignments (FIFO).
2. Doubly Linked List: Stores all student records, including students whose assignments have already been graded. It should support forward and backward traversal.

The system must also implement two sorting algorithms, the sorting algorithms will organize student records according to their grades.
- Selection Sort
- Insertion Sort


Student information
Attribute	Type	    Description
studentId	int	        Unique student ID
name	    String	    Student name
grade	    int	        Assignment grade (0-100)

**starter code**
`Student.java`:
```java
class Student {
    //create the attributes

    public Student(int studentId, String name, int grade) {
        


    }

    public String toString() {
        return studentId + " - " + name + " - " + grade;
    }
}

```

**Part A - Implement the Queue (Waiting Assignments)**

Create a Queue using a singly linked list.

  Method	            Description
- enqueue(Student s)	Add a student to the rear.
- dequeue()	            Remove and return the student at the front.
- isEmpty()	            Check whether the queue is empty.
- display()	            Display all waiting students.

Example:

Three students submit their assignments: Ali → Ayse → Mehmet
When the instructor calls dequeue(), Ali is graded first. The queue become: Ayse → Mehmet

**Starter Code:**

`StudentQueue.java`:
```java

public class StudentQueue {

    class Node {
        Student data;
        Node next;

        Node(Student data) {
            this.data = data;
        }
    }

    Node front;
    Node rear;

    // TODO 1: Check whether the queue is empty.
    public boolean isEmpty() {

        return false;
    }

    // TODO 2: Add a student to the rear of the queue.
    // Step 1: Create a new node.
    // Step 2: If the queue is empty, update front and rear.
    // Step 3: Otherwise, connect the current rear to the new node.
    // Step 4: Update rear.
    public void enqueue(Student s) {

    }

    // TODO 3: Remove and return the student at the front.
    // Step 1: Check whether the queue is empty.
    // Step 2: Store the data of the front node.
    // Step 3: Move front to the next node.
    // Step 4: If front becomes null, update rear to null.
    // Step 5: Return the removed student.
    public Student dequeue() {

        return null;
    }

    public void display() {
        Node current = front;

        System.out.println("\nWaiting Queue:");

        if (isEmpty()) {
            System.out.println("No students are waiting.");
            return;
        }

        while (current != null) {
            System.out.println(current.data);
            current = current.next;
        }
    }
}


```
**Part B - Implement the Doubly Linked List (Student Records)**
Create a Doubly Linked List to store all student records.

Each node must contain: Student data;
                        DNode next;
                        DNode prev;

Required methods:
- insertEnd(Student student): Insert a student at the end.
- search(int studentId): Search for a student by ID.
- updateGrade(int studentId, int newGrade): Update a student's grade.
- delete(int studentId): Delete a student by ID.
- displayForward(): Display records from head to tail.

The list should maintain both head and tail references.

Example: 
HEAD
 ↓
Ali ⇄ Ayse ⇄ Mehmet ⇄ Zeynep
                         ↑
                        TAIL

`StudentDoublyList.java`:
```java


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

    // TODO 1: Insert a student at the end.
    // Step 1: Create a new node.
    // Step 2: If the list is empty, update head and tail.
    // Step 3: Otherwise, connect the new node to the current tail.
    // Step 4: Update tail.
    public void insertEnd(Student student) {

    }

    // TODO 2: Search for a student using studentId.
    // Step 1: Start from head.
    // Step 2: Traverse the list.
    // Step 3: Compare each student's ID with the given ID.
    // Step 4: Return the student if found; otherwise return null.
    public Student search(int studentId) {

        return ;
    }

    // TODO 3: Update a student's grade.
    // Step 1: Search for the student while calling the search method.
    // Step 2: If found, update the grade and return true.
    // Step 3: Otherwise, return false.
    public boolean updateGrade(int studentId, int newGrade) {

        return false;
    }

    // TODO 4: Delete a student using studentId.
    // Step 1: Search for the node.
    // Step 2: If the node is the head, update head.
    // Step 3: Otherwise, connect its previous node to its next node.
    // Step 4: If the node is the tail, update tail.
    // Step 5: Otherwise, update the next node's prev reference.
    // Step 6: Return true if deleted, false otherwise.
    public boolean delete(int studentId) {

        return ;
    }

    // TODO 5: Display records from head to tail.
    public void displayForward() {
        Node current = head;

        System.out.println("\nStudent Records (Forward):");

        while (current != null) {
            System.out.println(current.data);
            current = current.next;
        }
    }

    // TODO 7: Implement Selection Sort (iterative).
    // Step 1: Start from the head.
    // Step 2: Assume the current node contains the minimum grade.
    // Step 3: Traverse the remaining nodes to find the minimum grade.
    // Step 4: Swap the Student references in the two nodes.
    // Step 5: Move to the next node and repeat.
    public void selectionSort() {

    }

    // TODO 8: Implement Insertion Sort (iterative).
    // Step 1: Start from the second node.
    // Step 2: Store the current student's information.
    // Step 3: Compare the current grade with previous grades.
    // Step 4: Swap the datas of each students
    // Step 5: Continue until the end of the list.
    public void insertionSort() {

    }
}

```

**Part C - Demo**

1. Create five student records.
2. Insert all students into the Doubly Linked List.
3. Add all students to the Queue.
4. Display the waiting queue.
5. Dequeue the first student.
6. Find that student in the Doubly Linked List and update their grade.
7. Repeat the grading process for two more students.
8. Display the remaining waiting queue.
9. Display all student records.
10. Search for a student using their ID.
11. Delete a student using their ID.
12. Sort all student records by grade using Insertion or Selection Sort.
13. Choose one of the sorting algorithms and display the records.

`Main.java`:
```java

public class Main {

    public static void main(String[] args) {

        StudentQueue waitingQueue = new StudentQueue();
        StudentDoublyList studentList = new StudentDoublyList();

        // TODO 1: Create five Student objects.
        /* Create the following students:
            Student ID	Name	Grade
            24444001	Ali	    0
            24444002	Ayse	0
            24444003    Mehmet	0
            24444004    Zeynep	0
            24444005    Can	    0*/


        // TODO 2: Insert all students into studentList.


        // TODO 3: Enqueue all students into waitingQueue.


        // TODO 4: Display the initial waiting queue.


        // TODO 5: Grade the first three students.
        // For each student:
        // a) Dequeue the student.
        // b) Assign the new grade.
        // c) Update the student's grade in studentList.
        // New grades: Ali = 80, Ayse = 95, Mehmet = 65.


        // TODO 6: Display the remaining waiting queue.


        // TODO 7: Search for student ID 24444004.
        // Display the student's information.


        // TODO 8: Delete student ID 24444005.


        // TODO 9: Display all student records.

        // TODO 10: Choose one of the sorting algorithms and display the record.
        // Apply Selection Sort or Insertion Sort.

    }
}

```

**Expected Output:**

```
Waiting Queue:
24444001 - Ali - 0
24444002 - Ayse - 0
24444003 - Mehmet - 0
24444004 - Zeynep - 0
24444005 - Can - 0

--- Grading Assignments ---
Ali graded: 80
Ayse graded: 95
Mehmet graded: 65

Waiting Queue:
24444004 - Zeynep - 0
24444005 - Can - 0

--- Search Student ---
Student found: 24444004 - Zeynep - 0

--- Delete Student ---
Student 24444005 deleted successfully.

Student Records (Forward):
24444001 - Ali - 80
24444002 - Ayse - 95
24444003 - Mehmet - 65
24444004 - Zeynep - 0

--- Selection Sort Result ---

Student Records (Forward):
24444004 - Zeynep - 0
24444003 - Mehmet - 65
24444001 - Ali - 80
24444002 - Ayse - 95

--- Insertion Sort Result ---

Student Records (Forward):
24444004 - Zeynep - 0
24444003 - Mehmet - 65
24444001 - Ali - 80
24444002 - Ayse - 95

```
**Part D - Complete the table with the correct time complexity**

Data structure Type	    Operation	                Best Case	Worst Case
Queue	                Enqueue (with rear)	            ?           ?
Queue	                Dequeue	                        ?           ?
Doubly Linked List	    Insert at end (with tail)	    ?           ?
Doubly Linked List	    Search by ID	                ?           ?
Doubly Linked List	    Delete by ID	                ?           ?
Selection Sort	        sorting	                        ?           ?
Insertion Sort	        sorting	                        ?           ?


Why do the sorting algorithms have different complexities?
Selection Sort
______ in all cases



Insertion Sort
Best case:_________


---