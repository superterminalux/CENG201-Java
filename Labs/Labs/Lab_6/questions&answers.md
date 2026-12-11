# Lab 6 - Questions & Answers

## Exercise 1 - Part D: Analysis

### 1. What is the current page after each operation?

| Operation | Current Page |
| :--- | :--- |
| Initial state | `null` (No page is open) |
| Visit Google | `google.com` |
| Visit YouTube | `youtube.com` |
| Go back | `google.com` |
| Visit Facebook | `Facebook.com` |
| Go back | `google.com` |
| Go forward | `Facebook.com` |
| Visit StackOverflow | `stackoverflow.com` |

### 2. What happens to the forward stack when a new page is visited?
When a new page is visited, `forwardStack` is completely cleared (all elements are popped). This happens because opening a new URL starts a new navigation path, so the old forward history is no longer valid.

### 3. Why are stacks appropriate for this problem?
Stacks follow the **LIFO (Last-In, First-Out)** principle. When a user clicks "Back", they want to return to the most recently visited page first. Similarly, clicking "Forward" should reopen the most recently backed-out page. Two stacks model this behavior naturally and efficiently.

### 4. Time complexity of each method

| Method | Time Complexity | Explanation |
| :--- | :---: | :--- |
| `push()` | O(1) | Adds a new node directly to the top without traversing. |
| `pop()` | O(1) | Removes the top node by updating one reference (`top = top.next`). |
| `peek()` | O(1) | Directly returns `top.data` without modifying the stack. |
| `visit()` | O(n) (worst case) | Pushing `currentPage` is O(1), but `clearStack(forwardStack)` pops all `n` elements one by one in a `while` loop. |
| `goBack()` | O(1) | Performs a constant number of O(1) operations (`isEmpty`, `push`, `pop`). |
| `goForward()` | O(1) | Performs a constant number of O(1) operations (`isEmpty`, `push`, `pop`). |

---

## Exercise 2 - Time Complexity Analysis

| Measurement | Complexity | Explanation |
| :--- | :---: | :--- |
| Time Complexity | O(n) | Each recursive call swaps two elements and moves `left` and `right` inward by 1. This takes `n / 2` calls with O(1) work per call. Dropping the constant factor gives O(n). |

---

## Homework

### A. Operation Complexity Analysis

| Operation | Singly Linked List | Doubly Linked List | Stack | Queue |
| :--- | :---: | :---: | :---: | :---: |
| Insert at beginning | O(1) | O(1) | O(1) *(push)* | N/A *(inserts at rear only)* |
| Insert at end | O(n) | O(1) | N/A *(inserts at top only)* | O(1) *(enqueue)* |
| Delete from beginning | O(1) | O(1) | O(1) *(pop)* | O(1) *(dequeue)* |
| Delete from end | O(n) | O(1) | N/A *(deletes from top only)* | N/A *(deletes from front only)* |
| Access the middle element | O(n) | O(n) | O(n) | O(n) |
| Search for a value | O(n) | O(n) | O(n) | O(n) |
| Peek at first/top element | O(1) | O(1) | O(1) | O(1) |

### B. Scenario Analysis

**Scenario 1:**
* **Data Structure:** **Stack** (linked-list based).
* **Complexity:** Both insertion (`push`) and deletion (`pop`) take **O(1)** time because they only update the `top` pointer.

**Scenario 2:**
* **Data Structure:** **Doubly Linked List** (with `head` and `tail` pointers).
* **Why it is more suitable:** Each node has both `next` and `prev` references, allowing forward and backward navigation between songs. Also, having `tail` and `prev` makes removing the last song direct without traversing the list.
* **Complexity of deleting the last element:** **O(1)** in a Doubly Linked List (with `tail`), whereas it is **O(n)** in a Singly Linked List because we must traverse from `head` to reach the node before the last one.

**Scenario 3:**
* **Data Structure:** **Queue** (linked-list based).
* **Complexities:** Insertion (`enqueue` at rear) is **O(1)** and deletion (`dequeue` from front) is **O(1)**.
* **Why a Stack is inappropriate:** A stack uses **LIFO** order, which would print the newest document first and delay earlier requests. A printer requires **FIFO (First-In, First-Out)** order.

### C. Sequence Analysis
List: `(Head) 10 -> 20 -> 30 -> 40 -> 50 -> null` *(No tail pointer)*

* **a. Time complexity of each operation:**
    1. Insert 5 at the beginning: **O(1)**
    2. Insert 60 at the end: **O(n)**
    3. Delete the node containing 30: **O(n)**
    4. Search for 40: **O(n)**
    5. Delete the last node: **O(n)**
    6. Access the middle element: **O(n)**
* **b. Operations requiring traversal:** Operations **2, 3, 4, 5, and 6** require traversing the list from `head`.
* **c. Deleting the last node in a Doubly Linked List (with `head` and `tail`):** The complexity improves from **O(n)** to **O(1)** because `tail.prev` gives direct access to the previous node (`tail = tail.prev; tail.next = null;`).
* **d. With 10,000 elements instead of 5:** All **O(n)** operations (**2, 3, 4, 5, and 6**) become significantly more expensive because their work grows linearly with the list size. Only operation **1** remains fast at **O(1)**.