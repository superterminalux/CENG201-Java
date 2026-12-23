# Airport Passenger and Flight Management System — Project Report
## Task 1: Passenger List (Singly Linked List)
### Test Scenario Output
```text
--- Initial Passenger List ---
101   | Yaren ALKAN        | TK1821   | Business   | Group 1
102   | Kaan AKINCI        | PC2190   | Economy    | Group 3
103   | Marcus VANCE       | EK122    | First      | Group 1
104   | Defne ARSLAN       | LH1301   | Economy    | Group 2
105   | Burak SAHIN        | TK2154   | Business   | Group 2

--- Removing Passenger (ID: 103) ---
Passenger id : 103 : Removed

--- Searching Passenger (ID: 104) ---
104   | Defne ARSLAN       | LH1301   | Economy    | Group 2 : Found

--- Final Passenger List ---
101   | Yaren ALKAN        | TK1821   | Business   | Group 1
102   | Kaan AKINCI        | PC2190   | Economy    | Group 3
104   | Defne ARSLAN       | LH1301   | Economy    | Group 2
105   | Burak SAHIN        | TK2154   | Business   | Group 2
```

### Analysis
At task 1, firstly I built a singly list in PassengerList using just a head pointer and a inner class with Node class without using a tail pointer. 
When addPassenger is empty big-O notation (time complexity) is equal O(1), when it's filled mean that it's not empty; the algorithm skips to next one till the last one, that is why the big-O notation (time complexity) is equal O(n).

For removePassenger method, if the targeted is there as a head it's directly remove in O(1) time complexity. If the targeted passenger ID is at the next of the head or if it's not in the list, the method walks through the nodes using prev and current pointers. It's O(n) time complexity. 
Similarly, findPassenger takes O(1) time when the ID is at the first node, and O(n) time complexity when it has to check all list node by node.

I prefer to use linked list, because it's better than a fixed-size arrays when new passengers are added or these passengers removed. If we want to change something like situations in previous sentence, in arrays, for upgrading the array there must be a new created a longer array and this requires for all each changes, but in a linked list; the size is dynamic and deletions update just the next link without shifting the all data.

In task1Demo; I added five passenger (whose IDs from 101 to 105). When passenger whose id is 103 (Marcus VANCE) was removed, the previous node directly linked to passenger whose id is 104 (Defne ARSLAN). Then the test statement finds ID =  104 correctly, and the final list shows that the four passengers stayed in correct order. 
---

## Task 2: Boarding Queue (FIFO)
### Test Scenario Output
```text
--- Initial Boarding Queue ---
101   | TK1821   | Time: 1005
102   | PC2190   | Time: 1008
103   | EK122    | Time: 1012
104   | LH1301   | Time: 1015
105   | TK2154   | Time: 1019
106   | TK1821   | Time: 1022
107   | PC2190   | Time: 1027
108   | EK122    | Time: 1030
Size of Queue is : 8

--- Processing Boarding Requests (Count: 3) ---
101   | TK1821   | Time: 1005 : Boarded
102   | PC2190   | Time: 1008 : Boarded
103   | EK122    | Time: 1012 : Boarded

--- Final Boarding Queue ---
104   | LH1301   | Time: 1015
105   | TK2154   | Time: 1019
106   | TK1821   | Time: 1022
107   | PC2190   | Time: 1027
108   | EK122    | Time: 1030
Size of Queue is : 5
```

### Analysis
At task 2, I used a queue to apply FIFO rule for defining boardingQueue. New requests add to back of queue with enqueue, and the oldest waiting request removes from the front with dequeue. Like reality, at a boarding line, people boards first who arrived first.

If I used a stack with LIFO rule logic, instead of a queue; the newest passenger would board first and the people who came earlier they would stay at the top of the stack and wait for a long time. Probably in a real airport this would cause big issues and confusions. 

Also, BoardingQueue uses linked list, so its size is dynamic and it doesn't have any fixed array size limit. It avoids to waste empty space after dequeue operations. In the BoardingQueue class, I use the both front and rear pointers. Then enqueue() adds a new boarding request directly to the back in O(1) time complexity, and dequeue() removes the first request from front in O(1) time complexity. I know that, because I update a counter on every add and remove operations. Only printQueue() will take O(n) time because it visits every of the waiting requests.

In task2Demo; I added 8 boarding requests (IDs from 101 to 108) and I processed 3 of them (whose ids' 101, 102, 103). In the final queue, 5 requests stayed in the order (IDs from 104 to 108).
---

## Task 3: Boarding History (LIFO Stack)
### Test Scenario Output
```text
--- Initial Boarding Stack ---
105   | TK2154   | Time: 1060
104   | LH1301   | Time: 1055
103   | EK122    | Time: 1052
102   | PC2190   | Time: 1048
101   | TK1821   | Time: 1045
Size of Stack is : 5

--- Top Boarding Record (Peek) ---
105   | TK2154   | Time: 1060 : Top

--- Popping Boarding Records (Count: 2) ---
105   | TK2154   | Time: 1060 : Removed
104   | LH1301   | Time: 1055 : Removed

--- Final Boarding Stack ---
103   | EK122    | Time: 1052
102   | PC2190   | Time: 1048
101   | TK1821   | Time: 1045
Stack size: 3
```

### Analysis
At task 3, I used stack with LIFO rule for defining the BoardingStack class to keep all completed boarding records. The newest and last record is always placed at the top of stack. Also push(), pop(), peek() and size() operations run in O(1) time complexity without scanning the list, but only printStack() takes O(n) time complexity value. 

If I used a queue instead of a stack for keeping the boarding history; the oldest record would stay at the front and the newest record would stay at the back of the queue. Because of that calling dequeue() operation would remove the earliest passenger instead of the recent one. This would make it hard to program users or other stuff to check the newest record. Accessing the newest record would take O(n) time work. Also, because BoardingStack is built with a linked list, it does not have a fixed array limit, because it's dynamic. 

In task3Demo; I added 5 boarding records (IDs from 101 to 105, times from 1045 to 1060). When I called peek() operation, it showed that latest record (ID 105, time 1060) without deleting it. When after called pop() operation twice, IDs 105 and 104 were removed. Then final stack kept totally 3 records (IDs 103, 102 and 101) from latest to oldest one. 
---

## Task 4: Integrated Airport System & Sorting
### Test Scenario Output
```text
--- Processing Boarding Requests (Count: 4) ---
101   | TK1821   | Time: 1005 : Boarded
102   | PC2190   | Time: 1008 : Boarded
103   | EK122    | Time: 1012 : Boarded
104   | LH1301   | Time: 1015 : Boarded

--- Final Passenger List ---
101   | Yaren ALKAN        | TK1821   | Business   | Group 1
102   | Kaan AKINCI        | PC2190   | Economy    | Group 3
103   | Marcus VANCE       | EK122    | First      | Group 1
104   | Defne ARSLAN       | LH1301   | Economy    | Group 2
105   | Burak SAHIN        | TK2154   | Business   | Group 2
106   | Selin KAYA         | TK1821   | First      | Group 1
107   | Emre YILMAZ        | PC2190   | Economy    | Group 1
108   | Zeynep DEMIR       | LH1301   | Business   | Group 1
109   | Mert OZTURK        | EK122    | Economy    | Group 2
110   | Ece CELIK          | TK2154   | First      | Group 2

--- Final Boarding Queue ---
105   | TK2154   | Time: 1019
Size of Queue is : 1

--- Final Boarding Stack ---
104   | LH1301   | Time: 1015
103   | EK122    | Time: 1012
102   | PC2190   | Time: 1008
101   | TK1821   | Time: 1005
107   | PC2190   | Time: 955
106   | TK1821   | Time: 950
Size of Stack is : 6

--- Sorted Passenger List (By Ticket Class) ---
103   | Marcus VANCE       | EK122    | First      | Group 1
106   | Selin KAYA         | TK1821   | First      | Group 1
110   | Ece CELIK          | TK2154   | First      | Group 2
101   | Yaren ALKAN        | TK1821   | Business   | Group 1
105   | Burak SAHIN        | TK2154   | Business   | Group 2
108   | Zeynep DEMIR       | LH1301   | Business   | Group 1
102   | Kaan AKINCI        | PC2190   | Economy    | Group 3
104   | Defne ARSLAN       | LH1301   | Economy    | Group 2
107   | Emre YILMAZ        | PC2190   | Economy    | Group 1
109   | Mert OZTURK        | EK122    | Economy    | Group 2
``` 

### Analysis
