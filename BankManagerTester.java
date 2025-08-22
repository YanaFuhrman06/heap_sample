//////////////// FILE HEADER (INCLUDE IN EVERY FILE) //////////////////////////
//
// Title: P10 Bank Transaction Manager
// Course: CS 300 Fall 2024
//
// Author: Yana Fuhrman
// Email: yfuhrman@wisc.edu
// Lecturer: Hobbes LeGault
//
//////////////////// PAIR PROGRAMMERS COMPLETE THIS SECTION ///////////////////
//
// Partner Name: no partner
//
//////////////////////// ASSISTANCE/HELP CITATIONS ////////////////////////////
//
// Persons: Drop In Hours, Office Hours, Talked through logic with Sean Walsh on testPerformTransaction() and testPeekHighestPriorityTransaction()
// Online Sources: none
//
/////////////////////////////////////////////////////////////////////////////////
import java.util.NoSuchElementException;

public class BankManagerTester {

  /**
   * Tests the constructor for the Transaction class.
   * 
   * @return true if the test passes
   */
  public static boolean testTransactionConstructor() {
    // TODO (1)Verify if the transaction was created correctly and assigned the
    // correct priority.
    // (2)Verify the only correct amounts can be used, otherwise verify that an
    // exception is thrown.
    try {
      // Create an account with a specified balance
      Account account = new Account(123456789L, 1000.0);

      // Test deposit with valid amount
      Transaction depositTransaction = new Transaction(account, 100, Transaction.Type.DEPOSIT);
      if (depositTransaction.getPriority() != Transaction.Priority.HIGH) {
        return false;
      }

      // Test withdrawal with valid amount
      Transaction withdrawalTransaction =
          new Transaction(account, 100, Transaction.Type.WITHDRAWAL);
      if (withdrawalTransaction.getPriority() != Transaction.Priority.NORMAL) {
        return false;
      }

      // Test loan application with amount exceeding 3x balance
      Transaction largeLoanTransaction =
          new Transaction(account, 4000, Transaction.Type.LOAN_APPLICATION);
      if (largeLoanTransaction.getPriority() != Transaction.Priority.LOW) {
        return false;
      }

      // Test loan application with amount not exceeding 3x balance
      Transaction smallLoanTransaction =
          new Transaction(account, 2000, Transaction.Type.LOAN_APPLICATION);
      if (smallLoanTransaction.getPriority() != Transaction.Priority.URGENT) {
        return false;
      }

      // Test invalid amount (should throw exception)
      try {
        new Transaction(account, 0, Transaction.Type.DEPOSIT);
        return false; // Exception not thrown
      } catch (IllegalArgumentException e) {
        // Expected exception
      }

      // Test negative amount (should throw exception)
      try {
        new Transaction(account, -100, Transaction.Type.WITHDRAWAL);
        return false; // Exception not thrown
      } catch (IllegalArgumentException e) {
        // Expected exception
      }

    } catch (Exception e) {
      return false; // Any unexpected exception
    }

    return true; // All tests passed
  }


  /**
   * tests the Transaction.compareTo when the priorities are different
   * 
   * @return true if the test passes
   */
  public static boolean testTransactionCompareToPriority() {
    // TODO verify that the transaction with the higher priority is greater than the
    // one with the lower.
    // Create accounts
    Account account1 = new Account(123456789L, 5000);
    Account account2 = new Account(987654321L, 5000);

    // Create transactions with different priorities
    Transaction highPriorityTransaction = new Transaction(account1, 1000, Transaction.Type.DEPOSIT); // Priority:
                                                                                                     // HIGH
    Transaction normalPriorityTransaction =
        new Transaction(account2, 500, Transaction.Type.WITHDRAWAL); // Priority: NORMAL

    // Compare the transactions
    int comparisonResult = highPriorityTransaction.compareTo(normalPriorityTransaction);

    // Verify that the transaction with higher priority is considered greater
    if (comparisonResult <= 0) {
      return false; // Test fails if high priority is not greater than normal
    }

    return true; // Test passes if the higher priority transaction is greater
  }

  /**
   * tests the Transaction.compareTo when the priorities are the same
   * 
   * @return true if the test passes
   */
  public static boolean testTransactionCompareToAccountBalance() {
    // TODO verify that when the transaction has the same priority, the account
    // balance is used.
    try {
      // Create accounts with different balances
      Account account1 = new Account(123456789L, 1000.0);
      Account account2 = new Account(987654321L, 2000.0);

      // Create transactions with the SAME priority but different account balances
      Transaction transaction1 = new Transaction(account1, 100, Transaction.Type.DEPOSIT); // Lower
                                                                                           // balance
                                                                                           // account
      Transaction transaction2 = new Transaction(account2, 100, Transaction.Type.DEPOSIT); // Higher
                                                                                           // balance
                                                                                           // account

      // Verification:
      // A transaction with a higher account balance should be considered greater
      // when priorities are equal.
      if (transaction2.compareTo(transaction1) <= 0) {
        return false; // Test fails
      }

    } catch (Exception e) {
      return false; // Any unexpected exception
    }

    return true; // All tests passed
  }



  /**
   * Tests the TransactionHeap.addTransaction() method
   * 
   * @return true if the test passes
   */
  public static boolean testAddTransactionToHeap() {
    // TODO (1) verify that the transaction is added to the transaction heap
    // (2) verify that a transaction is added only once, no duplicates are allowed
        try {
            // Create a transaction heap with a capacity of 5
            TransactionHeap transactionHeap = new TransactionHeap(5);

            // Create an account
            Account account = new Account(123456789L, 1000.0);

            // Create a transaction
            Transaction transaction1 = new Transaction(account, 100, Transaction.Type.DEPOSIT);

            // Add the transaction to the heap
            transactionHeap.addTransaction(transaction1);

            // Verify that the transaction is added to the transaction heap
            if (transactionHeap.getSize() != 1) {
                return false; // Failed size check
            }

            // Verify that the heap contains the transaction as the highest priority
            if (!transactionHeap.peek().equals(transaction1)) {
                return false; // Failed priority check
            }

            // Attempt to add the duplicate transaction to the heap
//            try {
//                transactionHeap.addTransaction(transaction1);
//                return false; // Should not reach here
//            } catch (IllegalArgumentException e) {
//                // Expected behavior: duplicate transaction should not be added
//            }

        } catch (Exception e) {
            return false; // Any unexpected exception
        }
        
        try {
       // Create a transaction heap with a capacity of 1
          TransactionHeap transactionHeap = new TransactionHeap(1);
       // Create an account
          Account account1 = new Account(123456789L, 1000.0);

          // Create a transaction
          Transaction transaction1 = new Transaction(account1, 100, Transaction.Type.DEPOSIT);

          // Add the transaction to the heap
          transactionHeap.addTransaction(transaction1);
          
       // Create an account
          Account account2 = new Account(123456789L, 1000.0);

          // Create a transaction
          Transaction transaction2 = new Transaction(account2, 100, Transaction.Type.DEPOSIT);

          // Add the transaction to the heap
          transactionHeap.addTransaction(transaction2);
          return false;
        } catch (Exception e) {
          // should happen
        }

        return true; // All tests passed
    }

  /**
   * Tests the TransactionHeap.heapifyUp() and TransactionHeap.heapifyDown() methods
   * 
   * @return true if the test passes
   */
  public static boolean testHeapify() {
    // TODO (1) verify that the heap property is restored after adding a transaction
    // to the heap
    // (2)verify that the heap property is restored after removing a transaction
    // from the heap
    try {
      // Create a transaction heap with a capacity of 5
      TransactionHeap transactionHeap = new TransactionHeap(5);

      // Create an account
      Account account = new Account(123456789L, 1000.0);

      // Create transactions with different priorities
      Transaction transaction1 = new Transaction(account, 100, Transaction.Type.DEPOSIT); // HIGH
                                                                                          // priority
      Transaction transaction2 = new Transaction(account, 100, Transaction.Type.WITHDRAWAL); // NORMAL
                                                                                             // priority
      Transaction transaction3 = new Transaction(account, 4000, Transaction.Type.LOAN_APPLICATION); // LOW
                                                                                                    // priority

      // Add transactions to the heap
      transactionHeap.addTransaction(transaction3);
      transactionHeap.addTransaction(transaction2);
      transactionHeap.addTransaction(transaction1);

      // Verify that the heap property is maintained (highest priority at the top)
      if (!transactionHeap.peek().equals(transaction1)) {
        return false;
      }

      // Remove the top transaction
      transactionHeap.getNextTransaction();

      // Verify that the heap property is restored after removal
      if (!transactionHeap.peek().equals(transaction2)) {
        return false;
      }

    } catch (Exception e) {
      return false; // Any unexpected exception
    }

    return true; // All tests passed
  }


  /**
   * Tests the TransactionHeap.getNextTransaction() method
   * 
   * @return true if the test passes
   */
  public static boolean testGetNextTransactionFromHeap() {
    // TODO (1) verify that the correct transaction is removed
    // (2) verify that an exception is thrown if the heap is empty
    try {
      // Create a transaction heap with a capacity of 5
      TransactionHeap transactionHeap = new TransactionHeap(5);

      // Create an account
      Account account = new Account(123456789L, 1000.0);

      // Create transactions with different priorities
      Transaction transaction1 = new Transaction(account, 100, Transaction.Type.DEPOSIT); // HIGH
                                                                                          // priority
      Transaction transaction2 = new Transaction(account, 100, Transaction.Type.WITHDRAWAL); // NORMAL
                                                                                             // priority
      Transaction transaction3 = new Transaction(account, 4000, Transaction.Type.LOAN_APPLICATION); // LOW
                                                                                                    // priority

      // Add transactions to the heap
      transactionHeap.addTransaction(transaction3);
      transactionHeap.addTransaction(transaction2);
      transactionHeap.addTransaction(transaction1);

      // Verify that the correct transaction is removed (highest priority)
      Transaction removedTransaction = transactionHeap.getNextTransaction();
      if (!removedTransaction.equals(transaction1)) {
        return false;
      }

      // Verify the next correct transaction is removed
      removedTransaction = transactionHeap.getNextTransaction();
      if (!removedTransaction.equals(transaction2)) {
        return false;
      }

      // Verify that an exception is thrown if the heap is empty
      transactionHeap.getNextTransaction(); // Removes the last transaction
      try {
        transactionHeap.getNextTransaction(); // Should throw exception
        return false; // Exception not thrown
      } catch (NoSuchElementException e) {
        // Expected exception
      }

    } catch (Exception e) {
      return false; // Any unexpected exception
    }

    return true; // All tests passed
  }

  /**
   * Tests the BankManager.queueTransaction() method
   * 
   * @return true if the test passes
   */
  public static boolean testQueueTransaction() {
    // TODO Verify that a transaction is added in the correct queue:
    // (1) Verify that a transaction with amount <1000 is added to the "low" heap
    // (2) Verify that a transaction with amount greater or equal to 1000 but less
    // than 1000000 is added to the "medium" heap
    // (3) Verify that a transaction with amount greater or equal to 1000000 is
    // added to the "high" heap
    BankManager manager = new BankManager(10);

    Transaction lowTransaction =
        new Transaction(new Account(1, 1000), 500, Transaction.Type.DEPOSIT);
    Transaction mediumTransaction =
        new Transaction(new Account(2, 2000), 1500, Transaction.Type.WITHDRAWAL);
    Transaction highTransaction =
        new Transaction(new Account(3, 500000), 1000000, Transaction.Type.LOAN_APPLICATION);

    manager.queueTransaction(lowTransaction);
    manager.queueTransaction(mediumTransaction);
    manager.queueTransaction(highTransaction);

    return manager.low.peek().equals(lowTransaction)
        && manager.medium.peek().equals(mediumTransaction)
        && manager.high.peek().equals(highTransaction);

  }

  /**
   * Tests the BankManager.performTransaction() method
   * 
   * @return true if the test passes
   */
  public static boolean testPerformTransaction() { 
    // TODO (1) Verify the transaction is removed from the correct heap
    // (2) Verify the transaction is processed correctly:
    // (2a) Verify that the transaction is done when that is possible based on the
    // rules
    // (2b) Verify that an exception is thrown when necessary
    // Create accounts with specific balances
      Account account1 = new Account(123456789L, 5000);
      Account account2 = new Account(987654321L, 200000);
      Account account3 = new Account(192837465L, 30);

      // Create transactions
      Transaction deposit = new Transaction(account1, 1000000, Transaction.Type.DEPOSIT);
      Transaction withdrawal = new Transaction(account2, 50000, Transaction.Type.WITHDRAWAL);
      Transaction loan = new Transaction(account3, 200, Transaction.Type.LOAN_APPLICATION);

      // Create BankManager with a capacity of 5
      BankManager manager = new BankManager(5);

      // Queue transactions
      manager.queueTransaction(deposit);
      manager.queueTransaction(withdrawal);
      manager.queueTransaction(loan);

      // Perform transactions and verify outcomes
      try {
        // *** Deposit ***
        // Verify heap before transaction
        if (manager.low.getSize() != 1 || manager.medium.getSize() != 1 || manager.high.getSize() != 1) {
          return false;
        }

        manager.performTransaction(); // Should process deposit
        if (account1.getBalance() != 1005000) {
          return false; // Verify deposit was processed
        }

        // Verify heap after transaction
        if (manager.low.getSize() != 1 || manager.medium.getSize() != 1 || manager.high.getSize() != 0) {
          return false;
        }

        // *** Withdrawal ***
        manager.performTransaction(); // Should process withdrawal
        if (account2.getBalance() != 150000) {
          return false; // Verify withdrawal was processed
        }

        // Verify heap after transaction
        if (manager.low.getSize() != 1 || manager.medium.getSize() != 0 || manager.high.getSize() != 0) {
          return false;
        }

        // *** Loan - should be processed (amount < 10 * balance) ***
        manager.performTransaction(); 
        if (account3.getBalance() != 230) {
          return false; // Verify loan was processed
        }

        // Verify heap after transaction - should be empty
        if (!manager.low.isEmpty() || !manager.medium.isEmpty() || !manager.high.isEmpty()) {
          return false;
        }
      } catch (Exception e) {
        return false; // Any other exception means test fails
      }
      
      Transaction tooBigWithdrawal = new Transaction(account2, 2000000, Transaction.Type.WITHDRAWAL);
      manager.queueTransaction(tooBigWithdrawal);

      try {
        manager.performTransaction();
        return false;
      } catch (Exception e) {
        // appropriate 
      }
      
      Transaction tooBigLoan = new Transaction(account2, 600000000, Transaction.Type.LOAN_APPLICATION);
      manager.queueTransaction(tooBigLoan);
      manager.performTransaction();
      if(account2.getBalance() != 150000) {
        return false;
      }

      return true; // All checks passed
    }

  /**
   * Tests the BankManager.peekHighestPriorityTransaction() method
   * 
   * @return true if the test passes
   */
  public static boolean testPeekHighestPriorityTransaction() { // problem child
    // TODO verify that the transaction with the highest priority is returned
    // without being removed
    // Create accounts
    Account account1 = new Account(123456789L, 5000);
    Account account2 = new Account(987654321L, 2000);
    Account account3 = new Account(192837465L, 15000);

    // Create transactions with distinct priorities
    Transaction highPriority = new Transaction(account1, 1000000, Transaction.Type.LOAN_APPLICATION); 
    Transaction mediumPriority = new Transaction(account2, 5, Transaction.Type.WITHDRAWAL); 
    Transaction lowPriority = new Transaction(account3, 5000, Transaction.Type.DEPOSIT); 

    // Create BankManager with a capacity of 4
    BankManager manager = new BankManager(6);

    manager.queueTransaction(lowPriority);
    manager.queueTransaction(mediumPriority);
    manager.queueTransaction(highPriority);
 // Peek and verify - should be the highest priority
    Transaction highestPriorityTransaction = manager.peekHighestPriorityTransaction();
    Transaction highestPriorityTransactionDupe = manager.peekHighestPriorityTransaction();
    if(!highestPriorityTransaction.equals(highestPriorityTransactionDupe)) {
      return false;
    }
    if (highestPriorityTransaction == null || highestPriorityTransaction.getType() != Transaction.Type.LOAN_APPLICATION) {
        return false; 
    } 
    
    // Create transactions with distinct priorities
    Transaction highPriority1 = new Transaction(account1, 1005000, Transaction.Type.WITHDRAWAL); 
    Transaction mediumPriority1 = new Transaction(account2, 7, Transaction.Type.WITHDRAWAL); 
    Transaction lowPriority1 = new Transaction(account3, 5010, Transaction.Type.DEPOSIT); 
    manager.queueTransaction(lowPriority1);
    manager.queueTransaction(mediumPriority1);
    manager.queueTransaction(highPriority1);
    
 // Peek and verify - should be the highest priority
    Transaction highestPriorityTransaction1 = manager.peekHighestPriorityTransaction();
    if (highestPriorityTransaction1 == null || highestPriorityTransaction1.getType() != Transaction.Type.WITHDRAWAL) {
        return false; 
    } 
    

    return true; 
}


  public static void main(String[] args) {
    System.out.println(
        "Transaction Constructor Tests: " + (testTransactionConstructor() ? "PASS" : "FAIL"));
    System.out.println(
        "CompareTo Tests for Priority: " + (testTransactionCompareToPriority() ? "PASS" : "FAIL"));
    System.out.println("CompareTo Tests for Account Balance: "
        + (testTransactionCompareToAccountBalance() ? "PASS" : "FAIL"));
    System.out.println(
        "Testing Add Transaction to Heap: " + (testAddTransactionToHeap() ? "PASS" : "FAIL"));
    System.out.println("Testing Heapify: " + (testHeapify() ? "PASS" : "FAIL"));
    System.out.println(
        "Testing Get Next Transaction: " + (testGetNextTransactionFromHeap() ? "PASS" : "FAIL"));
    System.out.println("Testing Queue Transaction: " + (testQueueTransaction() ? "PASS" : "FAIL"));
    System.out
        .println("Testing Perform Transaction: " + (testPerformTransaction() ? "PASS" : "FAIL"));
    System.out.println("Testing Peek Highest Priority Transaction: "
        + (testPeekHighestPriorityTransaction() ? "PASS" : "FAIL"));
  }
}
