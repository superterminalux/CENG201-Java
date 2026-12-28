# Airport Passenger and Flight Management System

CENG 201 — Data Structures and Algorithms term project implemented in Java from scratch without using built-in `java.util` collections.

## Project Structure

- `src/model/` — Data models (`Passenger`, `BoardingRequest`, `BoardingRecord`)
- `src/datastructures/` — Custom linked-list implementations (`PassengerList`, `BoardingQueue`, `BoardingStack`)
- `src/system/` — Integrated system logic (`AirportSystem`)
- `src/demo/` — Task demos and full simulation (`Task1Demo`, `Task2Demo`, `Task3Demo`, `Main`)
- `docs/` — Project report (`Project_Report.md`) and requirements (`Project_Requirements.md`)

## Implemented Tasks

- **Task 1 — Passenger List (Singly Linked List):** Supports adding, removing, searching by ID, and displaying passengers using a custom linked list with a `head` pointer.
- **Task 2 — Boarding Queue (FIFO):** Linked-list queue with `front` and `rear` pointers for O(1) `enqueue` and `dequeue` operations.
- **Task 3 — Boarding History (LIFO Stack):** Linked-list stack with O(1) `push`, `pop`, `peek`, and `size` operations.
- **Task 4 — Integrated System & Sorting:** Integrates all three data structures in `AirportSystem` and sorts passengers stably by `ticketClass` (`First` → `Business` → `Economy`) using Merge Sort.

## How to Run

1. Open the project in IntelliJ IDEA.
2. Run **Build > Rebuild Project**.
3. Execute any demo class under `src/demo/`:
   - `demo.Task1Demo`
   - `demo.Task2Demo`
   - `demo.Task3Demo`
   - `demo.Main`

## Future Work Note:

This project serves as the foundation for a more comprehensive airport management system currently in planning. The upcoming version will move beyond hardcoded demo scenarios by reading inputs externally (such as from CSV files) and offering interactive user workflows. 