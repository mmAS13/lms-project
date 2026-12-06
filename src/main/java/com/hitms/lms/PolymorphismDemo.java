package com.hitms.lms;

import java.util.List;

/** Lab 07 demo: calls an overridden method on a list of mixed item types. */
public class PolymorphismDemo {

    /** Creates a new PolymorphismDemo. */
    public PolymorphismDemo() { }

    /**
     * Prints the loan period of every item in a mixed catalogue.
     *
     * @param args not used
     */
    public static void main(String[] args) {
        List<LibraryItem> catalogue = List.of(
                new Book("Clean Code", "B-001"),
                new DVD("The Matrix", "D-014"),
                new Magazine("National Geographic", "M-102")
        );

        for (LibraryItem item : catalogue) {
            System.out.println(item + ": loan period = " + item.getLoanPeriodDays() + " days");
        }

        // Left commented out on purpose (Lab 07, Abstract-Class Proof):
        //LibraryItem untyped = new LibraryItem("Untyped Item", "X-000");
        // Compiler error: "LibraryItem is abstract; cannot be instantiated"
    }
}
