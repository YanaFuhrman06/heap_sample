# P10 Bank Transaction Manager

**CS 300 Fall 2024 – Final Project**  
**Author:** Yana Fuhrman (<yfuhrman@wisc.edu>)  
**Lecturer:** Hobbes LeGault  

> **Note:** This project is a student submission with pair-programming scaffolding and test stubs.  
> It implements a simple bank transaction system with prioritized processing.

---

## Project Overview

This project simulates a bank transaction processing system composed of the following main classes:

### Account
- Represents a bank account with an account number and a balance.
- Supports `deposit` and `withdraw` operations.
- Throws exceptions for invalid actions (e.g., negative deposits, overdrafts).

### Transaction
- Encapsulates a bank transaction with **priority semantics**.
- Implements `Comparable<Transaction>` to determine processing priority  
  (higher priority value → higher processing order).

### TransactionHeap
- A **max-heap (priority queue)** implementation for managing `Transaction` objects.
- Supports:
  - Adding a transaction
  - Peeking at the highest-priority transaction
  - Removing and returning the next transaction
- Maintains heap properties via `heapifyUp()` and `heapifyDown()`.

### Additional Project Components
- Test stubs and scaffolding for unit tests, including:
  - `testPerformTransaction()`
  - `testPeekHighestPriorityTransaction()`

---

## How to Run

### Prerequisites
- Java (JDK 11+ recommended)

### Steps
1. **Clone the repository.**
2. **Compile the source code:**
   ```bash
   javac -d bin src/**/*.java
