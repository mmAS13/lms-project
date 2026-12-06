package com.hitms.lms;

/** A DVD that can be borrowed for 7 days. */
public class DVD extends LibraryItem {

    /**
     * Creates a DVD.
     *
     * @param title  the title
     * @param itemId the unique id
     */
    public DVD(String title, String itemId) {
        super(title, itemId);
    }

    @Override
    public int getLoanPeriodDays() {
        return 7;
    }
}
