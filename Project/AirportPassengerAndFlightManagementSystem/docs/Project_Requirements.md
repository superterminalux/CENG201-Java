# **AIRPORT PASSENGER AND FLIGHT MANAGEMENT SYSTEM** 

# **General Requirements** 

For each project, students are expected to implement the required data structures **from scratch in Java** where specified. Standard library implementations such as LinkedList, Stack, Queue should not be used to replace the required implementations. 

Each project must demonstrate the interaction of: 

- **Linked List** 

- **Queue** 

- **Stack** 

- **Sorting Algorithm** 

Students should submit Java source code, test outputs, and written analysis according to the requirements of each task. 

# **PROJECT 2 — AIRPORT PASSENGER AND FLIGHT MANAGEMENT SYSTEM** 

# **Scenario** 

You are tasked with designing an **Airport Passenger and Flight Management system** that manages passengers, check-in requests, boarding, and passenger records. The system should: 

- Use a **Linked List** to store and manage passengers assigned to flights. 

- Use a **Queue** to manage passengers waiting for check-in or boarding. 

- Use a **Stack** to manage completed boarding records using LIFO behavior. 

● Include a **Sorting Algorithm** to organize passengers by boarding priority, check-in time, or ticket class. 

Your final task is to integrate all these components into a single simulation that demonstrates how these data structures interact in an airport environment. 

# **Airport Passenger and Flight Management system Simulation** 

# **Assignment Tasks** 

# **Task 1: Passenger List (Linked List Implementation — 25 Points)** 

**Objective:** Implement a Linked List to manage passengers assigned to a flight. 

# **1. Passenger Class:** 

Create a Passenger class with the following attributes: 

- passengerId (int): Unique passenger identifier. 

- name (String): Passenger's full name. 

- flightNumber (String): Flight assigned to the passenger. 

- ticketClass (String): Economy, Business, or First . 

- boardingGroup (int): Boarding group number. 

# **2. PassengerList Class:** 

Implement a singly Linked List with the following methods: 

- addPassenger(Passenger p) 

- removePassenger(int id) 

- findPassenger(int id) 

- printList() 

# **3. Test Scenario** 

- Add 5 passengers. 

- Remove one passenger by ID. 

- Search for one passenger by ID. 

- Print the final passenger list. 

# **4. Analysis Questions** 

- Explain the Big O time complexity for addPassenger, removePassenger, and findPassenger. 

- Explain why a Linked List can be useful when passengers are frequently inserted or removed. 

# **Points Distribution** 

- Java code for Passenger and PassengerList. **(10 pt)** 

- Output of the test scenario. **(7 pt)** 

- A short report (200–300 words) answering the analysis questions. **(8 pt)** 

# **Task 2: Boarding Queue (Queue Implementation — 20 Points)** 

**Objective:** Implement a Queue to manage passengers waiting for boarding to understand FIFO behavior. 

# **1. BoardingRequest Class** 

Create a BoardingRequest class with the following attributes: 

- passengerId (int): ID of the passenger requesting registration. 

- flightNumber (String): Flight Number being requested. 

- requestTime (long): Timestamp of the request. 

# **2. BoardingQueue Class** 

Implement a Queue using a Linked List with the following methods: 

- enqueue(BoardingRequest request): Add a boarding request to the queue. 

- dequeue(): Remove and return the first registration request. 

- size(): Return the number of requests in the queue. 

- printQueue(): Print all requests in the queue. 

# **3. Test Scenario** 

- Add 8 boarding requests. 

- Process (dequeue) 3 passengers. 

- Print the remaining queue. 

# **4. Analysis Questions** 

- Why is FIFO behavior appropriate for boarding? 

- What problems could occur if a Stack were used? 

# **Score Distribution** 

- Java code for BoardingRequest and BoardingQueue. **(8 pt)** 

- Output of the test scenario. **(5 pt)** 

- A short report (200–300 words) answering the analysis questions. **(7 pt)** 

# **Task 3: Boarding Record Stack (Stack Implementation — 20 Points)** 

**Objective:** Implement a Stack to manage recently completed boarding records and understand LIFO behavior. 

# **1. BoardingRecord Class** 

Attributes: 

- passengerId (int): ID of the passenger. 

- flightNumber (String): Flight Number that was dropped. 

- requestTime (long): Timestamp of the drop operation. 

# **2. BoardingStack Class** 

Implement a Stack using a Linked List with the following methods: 

- push(BoardingRecord record): Add a drop record. 

- pop(): Remove and return the top record. 

- peek(): View the most recent record without removing it. 

- printStack(): Print all drop records. 

# **3. Test Scenario** 

- Add 5 boarding records. 

- Process (pop) 2 records. 

- Print the remaining stack. 

# **4. Analysis Questions** 

- Why is LIFO behavior useful for maintaining recent boarding records? 

- What would happen if a Queue were used? 

# **Score Distribution** 

- Java code for BoardingRecord and BoardingStack. **(8 pt)** 

- Output of the test scenario. **(5 pt)** 

- A short report (200–300 words) answering the analysis questions. **(7 pt)** 

# **Task 4: Integrated Airport Management system (Advanced Problem — 25 Points)** 

**Objective:** Integrate all components and implement a priority-based boarding system. 

# **1. AirportSystem Class** 

Create a UniversitySystem class that integrates: 

- PassengerList for registered passengers. 

- BoardingQueue for boarding registration requests. 

 BoardingStack : for boarding-drop records. 

# **Include the following functionality:** 

- Add a passenger to the system à addPassenger(Passenger passenger) method 

- Add a boarding request to the queue à addBoardingRequest(BoardingRequest request) method 

- Add a boarding record to the stackà addBoardingRecord(BoardingRecord record) method 

- Process a boarding request à processBoardingRequest() method 

- Print the current system state à print methods for all the part (Linked List, Queue, Stack, sorting). 

# **2. Sorting Component** 

Add a sorting algorithm such as Bubble Sort, Insertion Sort, or Merge Sort to organize passengers by ticketClass. 

# **3. Test Scenario** 

- Add 10 passengers. 

- Add 5 boarding requests. 

- Add 2 boarding records. 

- Process 4 boarding requests. 

- Print the final system state. 

- Sort and print passengers by ticketClass. 

# **4. Analysis Questions** 

- Explain why you choose the sorting algorithm you selected. 

- Explain the time complexity of the sorting algorithm you selected. 

# **Points Distribution** 

- Java code for AirportSystem and supporting classes. **(10 pt)** 

- Output of the full test scenario. **(7 pt)** 

- A detailed report (300–400 words). **(8 pt)** 

# **Project Code and Report Part: 90 Points** 

# **Github Usage: 5 Points** 

# **Creativity: 5 Points** 

**TOTAL:100 points** 

