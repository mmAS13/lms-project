package com.hitms.lms;

import java.util.HashMap;
import java.util.Map;

/** Core catalogue logic: add, issue and return books. */
public class LibraryService {

    /** Creates a new LibraryService. */
    public LibraryService() { }

    /** title -> copies available. */
    private final Map<String, Integer> catalogue = new HashMap<>();

    /**
     * Adds copies of a title to the catalogue.
     *
     * @param title  the title of the book
     * @param copies the number of copies to add
     * @return the total copies available after adding
     */
    public int addBook(String title, int copies) {
        catalogue.merge(title, copies, Integer::sum);
        return catalogue.get(title);
    }

    /**
     * Issues one copy of the given title and returns the copies remaining.
     *
     * @param title the title of the book to issue
     * @return the number of copies remaining after the issue
     * @throws BookUnavailableException if no copies of title are available
     */
    public int issueBook(String title) throws BookUnavailableException {
        if (catalogue.getOrDefault(title, 0) <= 0) {
            throw new BookUnavailableException("'" + title + "' has no copies available.");
        }
        catalogue.merge(title, -1, Integer::sum);
        return catalogue.get(title);
    }

    /**
     * Returns one copy of the given title to the catalogue.
     *
     * @param title the title of the book being returned
     * @return the number of copies available after the return
     */
    public int returnBook(String title) {
        catalogue.merge(title, 1, Integer::sum);
        return catalogue.get(title);
    }
}
