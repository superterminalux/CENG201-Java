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
At task 1, I built a singly list as PassengerList using just a head pointer and a inside class with Node class without using a tail pointer. 
When addPassenger is empty big-O notation is equal O(1), when it's filled mean that it's not empty; the algorithm skips to next one till the last one, that is why the big-O notation is equal O(n). 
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
