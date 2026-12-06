package com.hitms.lms;

/** A magazine that can be borrowed for 3 days. */
public class Magazine extends LibraryItem {

    /**
     * Creates a magazine.
     *
     * @param title  the title
     * @param itemId the unique id
     */
    public Magazine(String title, String itemId) {
        super(title, itemId);
    }

    @Override
    public int getLoanPeriodDays() {
        return 3;
    }
}
