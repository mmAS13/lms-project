package com.hitms.lms;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class PatternsTest {

    @Test
    void singletonReturnsSameInstance() {
        assertSame(LibraryDatabase.getInstance(), LibraryDatabase.getInstance());
    }

    @Test
    void factoryCreatesCorrectSubtypes() {
        assertInstanceOf(Book.class, LibraryItemFactory.createLibraryItem("book", "t", "1"));
        assertInstanceOf(DVD.class, LibraryItemFactory.createLibraryItem("DVD", "t", "2"));
        assertInstanceOf(Magazine.class, LibraryItemFactory.createLibraryItem("magazine", "t", "3"));
    }

    @Test
    void factoryRejectsUnknownType() {
        assertThrows(IllegalArgumentException.class,
                () -> LibraryItemFactory.createLibraryItem("vinyl", "t", "4"));
    }

    @Test
    void loanPeriodsArePolymorphic() {
        assertEquals(14, new Book("a", "1").getLoanPeriodDays());
        assertEquals(7, new DVD("b", "2").getLoanPeriodDays());
        assertEquals(3, new Magazine("c", "3").getLoanPeriodDays());
    }

    @Test
    void observerIsNotifiedWhenOverdue() {
        List<String> log = new ArrayList<>();
        Loan loan = new Loan(new Book("Clean Code", "B-001"), "Aisha");
        loan.addObserver((item, member) -> log.add(member + ":" + item));
        loan.notifyOverdue();
        assertEquals(List.of("Aisha:Clean Code (B-001)"), log);
    }
}
