# Lab 6: Algorithm Analyses and Recursive Algortihms

## Exercise 1 - Browser History Management

**Objective:** By completing this exercise, you will learn how to implement a stack using a linked list and use two stacks to simulate browser navigation. They will also analyze the time complexity of each operation.

**Problem Statement:**
Implement a simplified browser history system.

A browser allows users to:
- Visit a new webpage.
- Go back to the previous webpage.
- Go forward to the next webpage.
- Display the current webpage.
You must implement the history using two stacks.

LAB6_Exercise1/
│── Node.java - Represents a node in the linked list
├── Stack.java - Implements a stack using linked nodes.
├── BrowserHistory.java - Manages browser navigation using two stacks.
├── BrowserDemo.java - Tests the browser history operations.



**Starter Code**:

`Node.java`:
```java
class Node {
    String data; //The URL of a webpage
    Node next;

    public Node(String data) {
        this.data = data;
        this.next = null;
    }
}

```
**A. Implement a Stack**
- Create an String-based stack using a linked list.

- Implements the methods bellow inside Stack Class: 
  1. public void push(String value);
  2. public String pop();
  3. public String peek();
  4. public boolean isEmpty();
  5. public void display();

`Stack.java`:
```java

public class Stack {

    private Node top;

    public Stack() {
        top = null;
    }

    // STEP 1:
    // Implement push().
    // 1. Create a new Node using the given value.
    // 2. Set the new node's next reference to the current top.
    // 3. Update top to point to the new node.

    public void push(String value) {

    }

    // STEP 2:
    // Implement pop().
    // 1. Check whether the stack is empty.
    // 2. If it is empty, return null.
    // 3. Store the data of the top node.
    // 4. Move top to the next node.
    // 5. Return the stored data.

    public String pop() {

    }

    // STEP 3:
    // Implement peek().
    // 1. Check whether the stack is empty.
    // 2. If empty, return null.
    // 3. Otherwise, return the data of the top node.
    // Do not remove the node.

    public String peek() {

    }

    // STEP 4:
    // Return true if top is null.
    // Otherwise, return false.

    public boolean isEmpty() {

    }

    public void display() {

        if (isEmpty()) {
            System.out.println("Empty");
            return;
        }

        Node current = top;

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

**B. Implement BrowserHistory Class**

Task: Use two stacks to manage browser navigation.
- backButtonStack: Stores previously visited webpages.
- forwardButtonStack: Stores webpages that can be visited again using the Forward operation.
- currentPage: Stores the webpage currently displayed.

- Implements the following methods:
  1. public void visit(String url);
  2. public void goBack();
  3. public void goForward();
  4. public void displayCurrentPage();

Rules:
- When visiting a new page, push the current page onto the back stack.
- When visiting a new page, clear the forward stack.
- When going back, push the current page onto the forward stack and pop a page from the back stack.
- When going forward, push the current page onto the back stack and pop a page from the forward stack.
- If a stack is empty, the corresponding navigation operation cannot be performed.

**Starter Code**:
`BrowserHistory.java`:
```java

public class BrowserHistory {

    private Stack backStack;
    private Stack forwardStack;
    private String currentPage;

    public BrowserHistory() {
        backStack = new Stack();
        forwardStack = new Stack();
        currentPage = null;
    }

    // STEP 1: Implement visit(String url).
    // 1. If currentPage is not null, push it onto backStack.
    // 2. Assign url to currentPage.
    // 3. Clear forwardStack because visiting a new page creates a new navigation path.
    // 4. Print the visited webpage. Ex: ("Visited: " + currentPage)

    public void visit(String url) {

    }

    // STEP 2: Implement goBack().
    // 1. Check whether backButtonStack is empty. İf empty, give a message as ("Cannot go back!") and return
    // 3. Push currentPage onto forwardButtonStack.
    // 4. Pop the previous webpage from backSButtontack.
    // 5. Assign the popped webpage to currentPage.
    // 6. Print the current webpage. EX:("Went back to: " + currentPage)

    public void goBack() {

    }

    // STEP 3: Implement goForward().
    // 1. Check whether forwardStack is empty. If empty, print a message ("Cannot go forward!") and return.
    // 3. Push currentPage onto backButtonStack.
    // 4. Pop a webpage from forwardButtonStack.
    // 5. Assign it to currentPage.
    // 6. Print the current webpage. ("Went forward to: " + currentPage)

    public void goForward() {

    }

    // STEP 4: Display the current webpage.
    // If currentPage is null, print that no page is open.
    // Otherwise, print the currentPage.

    public void displayCurrentPage() {

    }

    // STEP 5: ClearStack
    // Clear all elements from a stack.
    // Use pop() repeatedly until the stack becomes empty. (use while loop)
    // This method is needed when visiting a new webpage.

    private void clearStack(Stack stack) {

    }

    public void displayHistory() {
        System.out.println("\n========== BROWSER HISTORY ==========");

        System.out.println("Current page: " + currentPage);

        System.out.print("Back stack (top -> bottom): ");
        backStack.display();

        System.out.print("Forward stack (top -> bottom): ");
        forwardStack.display();

        System.out.println("=====================================");

    }
}
```

**C. Demo Part**

`BrowserDemo.java`:
```java

public class BrowserDemo {
    public static void main(String[] args) {

        BrowserHistory browser = new BrowserHistory();

        // STEP 1: Visit three webpages.
        browser.visit("google.com");
        browser.visit("youtube.com");
        browser.goBack();

        browser.visit("Facebook.com");
        browser.goBack();

        // STEP 3: Go forward once.
        browser.goForward();

        // STEP 4: Visit a new webpage.
        browser.visit("stackoverflow.com");

        // STEP 5: Display the current webpage.
        browser.displayCurrentPage();

        // STEP 6: Display the complete browser history.
        browser.displayHistory();
    }
}

```

**Expected Output**:

```
Visited: google.com
Visited: youtube.com
Went back to: google.com
Visited: Facebook.com
Went back to: google.com
Went forward to: Facebook.com
Visited: stackoverflow.com
Current page: stackoverflow.com

========== BROWSER HISTORY ==========
Current page: stackoverflow.com
Back stack (top -> bottom): Facebook.com -> google.com
Forward stack (top -> bottom): Empty
=====================================

```

**D. Snalysis:**

Answer the questions bellow:
1. What is the current page after each operation?
Operation               Current page
Initial state	        
Visit Google	        
Visit YouTube	        
Go back	                
Visit Facebook	        
Go back	                
Go forward	            
Visit StackOverflow	    

2. What happens to the forward stack when a new page is visited?


3. Why are stacks appropriate for this problem?



4. Found the time complexity of each methods bellow:
Method      Time Complexity	        Explanation
push()	          ?	                    ?
pop()	          ?	                    ?
peek()	          ?	                    ?
visit()	          ?	(worst Case)        ?
goBack()	      ?	                    ?
goForward()	      ?	                    ?
---



## Exercise 2: Reverse an Array Using Recursion

**Problem statement**: Write a Java program that reverses an array of integer values using a recursive function.

Your program should:
1. Create an integer array.
2. Display the original array.
3. Reverse the array using recursion.
4. Display the reversed array.

Important requirements:
- You must use **recursion**.
- **Do not use another array** to store the reversed values.
- **Do not use loops** inside the recursive method.
- Reverse the original array by swapping its elements.

**Starter Code:**

`ReverseArray.java`:
```java

public class ReverseArray {

    public static void reverseArray(int[] arr, int left, int right) {

        // Step 1: Write the base case.
        // If left >= right, there is nothing left to swap.
        

        // Step 2: Store the value at the left index in a temporary variable.
        

        // Step 3: Move the value at the right index to the left index.
        

        // Step 4: Put the temporary value at the right index.
        

        // Step 5: Make a recursive call.

        // Move left one position forward.

        // Move right one position backward.
        
    }

    public static void displayArray(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {

        //create numbers array with 10,20,30,40,50 
        

        System.out.println("Original array:");
        displayArray(numbers);

        //call reverseArray with the right parameters


        System.out.println("Reversed array:");
        displayArray(numbers);
    }
}

```


**Expected Output:**

```
Original array:
10 20 30 40 50

Reversed array:
50 40 30 20 10
```

- Found the Time complexity and explain:
Measurement	        Complexity	        Explanation
Time complexity	       ?                     ?

---

## HOMEWORK:

A university system stores student IDs and performs several operations on them. Consider the following four data structures:
1. Singly Linked List
2. Doubly Linked List
3. Stack (implemented using a linked list)
4. Queue (implemented using a linked list)

Assume the following conditions:
- A linked list maintains a reference to its head.
- A doubly linked list maintains references to both head and tail.
- A stack maintains a reference to its top.
- A queue maintains references to both front and rear.
- All structures initially contain \(n\) elements.
- Each operation is performed individually.

**A. Operation complexity analysis:**

Complete the following table. Write the time complexity of each operation.

Operation	                Singly Linked List	    Doubly Linked List	    Stack	    Queue
Insert at beginning	                ?	                    ?	              ?	          ?
Insert at end	                    ?	                    ?	              ?	          ?
Delete from beginning	            ?	                    ?	              ?	          ?
Delete from end	                    ?	                    ?	              ?	          ?
Access the middle element	        ?	                    ?	              ?	          ?
Search for a value	                ?	                    ?	              ?	          ?
Peek at first/top element	        ?	                    ?	              ?	          ?


**B. Analyze the following scenarios:**

For each scenario, identify the most appropriate data structure and explain why.

Scenario 1:
A system frequently inserts new elements at the beginning and deletes elements from the beginning.
- Which data structure would you choose?
- What is the complexity of both operations?

Scenario 2:
A music playlist allows users to move both forward and backward through songs. The system frequently removes the last song.
- Which data structure would you choose?
- Why is a doubly linked list more suitable than a singly linked list?
- What is the complexity of deleting the last element in each structure?

Scenario 3:
A printer receives printing requests. The first document submitted must be printed first.
- Which data structure should be used?
- What are the complexities of insertion and deletion?
- Why would a stack be inappropriate?

**C. Analyze the sequence:**

Consider a singly linked list: (Head)10 → 20 → 30 → 40 → 50 → null

There is **no tail pointer** for this exercise!!

The following operations are performed sequentially:
1. Insert 5 at the beginning.
2. Insert 60 at the end.
3. Delete the node containing 30.
4. Search for 40.
5. Delete the last node.
6. Access the middle element.

Answer the questions:
a. Determine the time complexity of each operation.
b. Which operation requires traversing the list?
c. How would the complexity of deleting the last node change if this were a doubly linked list with both head and tail references?
d. If the list contains 10,000 elements instead of 5, which operations become significantly more expensive?
---