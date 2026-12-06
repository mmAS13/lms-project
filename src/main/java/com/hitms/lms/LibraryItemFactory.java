package com.hitms.lms;

/** Factory that hides which concrete LibraryItem subclass gets created. */
public class LibraryItemFactory {

    /** Creates a new LibraryItemFactory. */
    public LibraryItemFactory() { }

    /**
     * Returns the correct LibraryItem subclass instance for the given type.
     *
     * @param itemType one of "book", "dvd" or "magazine" (case-insensitive)
     * @param title    the title of the item
     * @param itemId   the unique id of the item
     * @return a new Book, DVD or Magazine
     * @throws IllegalArgumentException if itemType is unknown
     */
    public static LibraryItem createLibraryItem(String itemType, String title, String itemId) {
        return switch (itemType.toLowerCase()) {
            case "book" -> new Book(title, itemId);
            case "dvd" -> new DVD(title, itemId);
            case "magazine" -> new Magazine(title, itemId);
            default -> throw new IllegalArgumentException("Unknown item type: " + itemType);
        };
    }

    /**
     * Lab 08 Task 2 demo.
     *
     * @param args not used
     */
    public static void main(String[] args) {
        LibraryItem item = createLibraryItem("dvd", "The Matrix", "D-014");
        System.out.println(item.getClass().getSimpleName() + " -> " + item.getLoanPeriodDays() + " days");
    }
}
