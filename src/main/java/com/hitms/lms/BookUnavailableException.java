package com.hitms.lms;

/** Checked exception thrown when a requested book has no copies left. */
public class BookUnavailableException extends Exception {

    private static final long serialVersionUID = 1L;

    /**
     * Creates the exception.
     *
     * @param message a clear description of what is unavailable
     */
    public BookUnavailableException(String message) {
        super(message);
    }
}
