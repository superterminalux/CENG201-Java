## Part D - Complete the table with the correct time complexity**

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


## Part D - Time Complexity Analysis

| Data Structure Type | Operation | Best Case | Worst Case |
| :--- | :--- | :---: | :---: |
| Queue | Enqueue (with rear) | O(1) | O(1) |
| Queue | Dequeue | O(1) | O(1) |
| Doubly Linked List | Insert at end (with tail) | O(1) | O(1) |
| Doubly Linked List | Search by ID | O(1) | O(n) |
| Doubly Linked List | Delete by ID | O(1) | O(n) |
| Selection Sort | Sorting | O(n²) | O(n²) |
| Insertion Sort | Sorting | O(n) | O(n²) |

### Why do the sorting algorithms have different complexities?

* **Selection Sort:** **O(n²)** in all cases. Even if the list is already sorted, Selection Sort always scans the entire remaining unsorted part to find the minimum element.
* **Insertion Sort:** Best case: **O(n)**. If the list is already sorted, each element is compared only once with the previous element and no swaps are needed, so the inner loop stops immediately.