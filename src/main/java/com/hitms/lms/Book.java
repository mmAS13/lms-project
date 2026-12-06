package com.hitms.lms;

/** A book that can be borrowed for 14 days. */
public class Book extends LibraryItem {

    /**
     * Creates a book.
     *
     * @param title  the title
     * @param itemId the unique id
     */
    public Book(String title, String itemId) {
        super(title, itemId);
    }

    @Override
    public int getLoanPeriodDays() {
        return 14;
    }
}
