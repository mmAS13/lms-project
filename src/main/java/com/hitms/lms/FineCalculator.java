package com.hitms.lms;

/** Calculates overdue fines (Lab 11 refactored version). */
public class FineCalculator {

    /** Creates a new FineCalculator. */
    public FineCalculator() { }

    private static final int GRACE_PERIOD_DAYS = 5;
    private static final double FINE_PER_DAY = 0.5;
    private static final double MAX_FINE = 20.0;

    /**
     * Calculates the fine for an overdue item: no charge for the first 5 days, then 0.5 per day, capped at 20.0.
     *
     * @param daysOverdue how many days past the due date
     * @return the fine, between 0 and the maximum fine
     */
    public double calculateFine(int daysOverdue) {
        int chargeableDays = chargeableDays(daysOverdue);
        double fine = chargeableDays * FINE_PER_DAY;
        return capFine(fine);
    }

    private int chargeableDays(int daysOverdue) {
        return Math.max(0, daysOverdue - GRACE_PERIOD_DAYS);
    }

    private double capFine(double fine) {
        return Math.min(fine, MAX_FINE);
    }
}
