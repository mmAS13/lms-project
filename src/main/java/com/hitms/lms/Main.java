package com.hitms.lms;

/** End-to-end demo of the Library Management System (Lab 14). */
public class Main {

    /** Creates a new Main. */
    public Main() { }

    /**
     * Runs the demo: add a book, issue and return it, then trigger an overdue notification.
     *
     * @param args not used
     */
    public static void main(String[] args) {
        LibraryService service = new LibraryService();
        FineCalculator fines = new FineCalculator();
        LibraryDatabase db = LibraryDatabase.getInstance();

        // 1. Add a book
        System.out.println("Added 'Clean Code'. Copies available: " + service.addBook("Clean Code", 2));
        LibraryItem book = LibraryItemFactory.createLibraryItem("book", "Clean Code", "B-001");
        db.records.put(book.getItemId(), book.getTitle());

        // 2. Issue and return
        try {
            System.out.println("Issued 1 copy. Remaining: " + service.issueBook("Clean Code"));
            System.out.println("Issued 1 copy. Remaining: " + service.issueBook("Clean Code"));
            System.out.println("Issued 1 copy. Remaining: " + service.issueBook("Clean Code"));
        } catch (BookUnavailableException e) {
            System.out.println("Error: " + e.getMessage());
        }
        System.out.println("Returned 1 copy. Available: " + service.returnBook("Clean Code"));

        // 3. Overdue notification + fine
        Loan loan = new Loan(book, "Aisha Khan");
        loan.addObserver((item, member) ->
                System.out.println("[EMAIL] " + member + ", please return '" + item + "' -- it is overdue."));
        loan.notifyOverdue();
        System.out.println("Fine for 12 days overdue: " + fines.calculateFine(12));
    }
}
