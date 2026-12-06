package com.hitms.lms;

/** Observer that is told when a loan becomes overdue. */
@FunctionalInterface
public interface LoanObserver {

    /**
     * Called when the loan is overdue.
     *
     * @param item       the overdue item
     * @param memberName the member who borrowed it
     */
    void onOverdue(LibraryItem item, String memberName);
}
