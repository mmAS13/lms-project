package com.hitms.lms;

/**
 * Abstract base class for everything a library can lend out.
 * Concrete subclasses must define their own loan period.
 */
public abstract class LibraryItem {

    /** Title of the item. */
    protected final String title;

    /** Unique identifier of the item, for example {@code B-001}. */
    protected final String itemId;

    /**
     * Creates a library item.
     *
     * @param title  the title of the item
     * @param itemId the unique id of the item
     */
    protected LibraryItem(String title, String itemId) {
        this.title = title;
        this.itemId = itemId;
    }

    /**
     * Returns the number of days this item type may be borrowed for.
     *
     * @return the loan period in days
     */
    public abstract int getLoanPeriodDays();

    /**
     * Returns the title of the item.
     *
     * @return the title
     */
    public String getTitle() {
        return title;
    }

    /**
     * Returns the unique id of the item.
     *
     * @return the item id
     */
    public String getItemId() {
        return itemId;
    }

    @Override
    public String toString() {
        return title + " (" + itemId + ")";
    }
}
