package com.hitms.lms;

import java.util.ArrayList;
import java.util.List;

/** Subject that notifies registered observers when a loan is overdue. */
public class Loan {

    private final LibraryItem item;
    private final String memberName;
    private final List<LoanObserver> observers = new ArrayList<>();

    /**
     * Creates a loan.
     *
     * @param item       the borrowed item
     * @param memberName the member who borrowed it
     */
    public Loan(LibraryItem item, String memberName) {
        this.item = item;
        this.memberName = memberName;
    }

    /**
     * Registers an observer.
     *
     * @param observer the observer to notify on overdue
     */
    public void addObserver(LoanObserver observer) {
        observers.add(observer);
    }

    /** Notifies every registered observer that this loan is overdue. */
    public void notifyOverdue() {
        for (LoanObserver observer : observers) {
            observer.onOverdue(item, memberName);
        }
    }

    /**
     * Lab 08 Task 3 demo: Singleton + Factory + Observer together.
     *
     * @param args not used
     */
    public static void main(String[] args) {
        LibraryDatabase db = LibraryDatabase.getInstance();
        LibraryItem dvd = LibraryItemFactory.createLibraryItem("dvd", "The Matrix", "D-014");
        db.records.put(dvd.getItemId(), dvd.getTitle());

        Loan loan = new Loan(dvd, "Aisha Khan");
        loan.addObserver((item, memberName) ->
                System.out.println("[EMAIL] " + memberName + ", please return '" + item + "' -- it is overdue."));
        loan.notifyOverdue();
    }
}
