package com.hitms.lms;

import java.util.HashMap;
import java.util.Map;

/** Singleton: a single, shared in-memory "connection" to the library catalogue. */
public class LibraryDatabase {

    private static LibraryDatabase instance;

    /** Shared records, mapping item id to title. */
    public final Map<String, String> records = new HashMap<>();

    private LibraryDatabase() { }

    /**
     * Returns the one shared instance, creating it on first use.
     * The method is synchronized so two threads can never create two instances.
     *
     * @return the single LibraryDatabase instance
     */
    public static synchronized LibraryDatabase getInstance() {
        if (instance == null) {
            instance = new LibraryDatabase();
        }
        return instance;
    }

    /**
     * Lab 08 Task 1 demo.
     *
     * @param args not used
     */
    public static void main(String[] args) {
        LibraryDatabase db1 = LibraryDatabase.getInstance();
        LibraryDatabase db2 = LibraryDatabase.getInstance();
        db1.records.put("B-001", "Clean Code");
        System.out.println(db2.records);   // sees the same data
        System.out.println(db1 == db2);    // true -- same object
    }
}
