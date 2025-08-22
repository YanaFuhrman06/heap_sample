//////////////// FILE HEADER (INCLUDE IN EVERY FILE) //////////////////////////
//
// Title:    P10 Bank Transaction Manager
// Course:   CS 300 Fall 2024
//
// Author:   Yana Fuhrman
// Email:    yfuhrman@wisc.edu
// Lecturer: Hobbes LeGault
//
//////////////////// PAIR PROGRAMMERS COMPLETE THIS SECTION ///////////////////
// 
// Partner Name:    no partner
//
//////////////////////// ASSISTANCE/HELP CITATIONS ////////////////////////////
//
// Persons: Drop In Hours, Office Hours, Talked through logic with Sean Walsh on testPerformTransaction() and testPeekHighestPriorityTransaction()
// Online Sources:  none
//
/////////////////////////////////////////////////////////////////////////////////
import java.util.NoSuchElementException;

public class BankManager {
	protected TransactionHeap low;
	protected TransactionHeap medium;
	protected TransactionHeap high;

	public BankManager(int capacity) {
		low = new TransactionHeap(capacity);
		medium = new TransactionHeap(capacity);
		high = new TransactionHeap(capacity);
	}

	/**
	 * Gets and removes the next transaction from the priority queues. Take the
	 * transaction from the highest available priority queue (high -> medium ->
	 * low).
	 * 
	 * @return The next transaction to process, null if there are no transactions.
	 */
	public Transaction getNextTransaction() {
	    if (!high.isEmpty()) {
	        return high.getNextTransaction();
	    }
	    if (!medium.isEmpty()) {
	        return medium.getNextTransaction();
	    }
	    if (!low.isEmpty()) {
	        return low.getNextTransaction();
	    }
	    return null;
	}


	/**
	 * Gets the highest priority transaction from the priority queues without
	 * removing it. Take the transaction from the highest available priority queue
	 * (high -> medium -> low).
	 * 
	 * @return the transaction with highest priority from all heaps and null if
	 *         there are no transactions.
	 */
	public Transaction peekHighestPriorityTransaction() {
	    if (!high.isEmpty()) {
	        return high.peek();
	    }
	    if (!medium.isEmpty()) {
	        return medium.peek();
	    }
	    if (!low.isEmpty()) {
	        return low.peek();
	    }
	    return null;
	}

	/**
	 * Adds a transaction to the BankManager according to the amount that the
	 * transaction is for low: < 1000 medium: 1000 <= t < 1000000 high: >= 1000000
	 * 
	 * @param transaction the transaction to add to the BankManager
	 */
	public void queueTransaction(Transaction transaction) {
	    double amount = transaction.getAmount();
	    if (amount >= 1000000) {
	        high.addTransaction(transaction);
	    } else if (amount >= 1000) {
	        medium.addTransaction(transaction);
	    } else {
	        low.addTransaction(transaction);
	    }
	}

	/**
	 * Removes and processes the next transaction in the priority queue. Withdrawals
	 * should remove the amount from the balance, deposits should add the amount to
	 * the balance, and loan applications add the amount to the balance only if the
	 * loan amount is less than ten (10) times the account's current balance.
	 * 
	 * @throws NoSuchElementException if there are no transactions to process
	 * @throws IllegalStateException  if the account would overdraft
	 */
	public void performTransaction() {
	    Transaction transaction = getNextTransaction();
	    if (transaction == null) {
	        throw new NoSuchElementException("No transactions to process.");
	    }

	    Account account = transaction.getUser();
	    double amount = transaction.getAmount();
	    Transaction.Type type = transaction.getType();

	    switch (type) {
	        case DEPOSIT:
	            account.deposit(amount);
	            break;
	        case WITHDRAWAL:
	            if (account.getBalance() < amount) {
	                throw new IllegalStateException("Insufficient funds for withdrawal.");
	            }
	            account.withdraw(amount);
	            break;
	        case LOAN_APPLICATION:
	            if (amount < 10 * account.getBalance()) {
	                account.deposit(amount);
	            }
	            break;
	        default:
	            throw new IllegalArgumentException("Unknown transaction type.");
	    }
	}

}
