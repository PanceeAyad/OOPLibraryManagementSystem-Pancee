package org.example;

public abstract class LibraryItem {
    // ---- static members (shared by ALL items) ----
    private static int totalItemsCreated = 0;
    private static int nextNumber = 1;

    // ---- instance fields (private = encapsulation) ----
    private final String id;
    private String title;
    private boolean borrowed;

    public LibraryItem(String title) {
        validateTitle(title);                 // validate FIRST, so a bad item does not consume an id
        this.title = title.trim();
        this.id = "ITEM-" + nextNumber++;     // ITEM-1, ITEM-2, ...
        this.borrowed = false;
        totalItemsCreated++;
    }

    private static void validateTitle(String title) {
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("Title cannot be null or empty.");
        }
    }

    // ---- getters / setters ----
    public String getId() {
        return id;                            // no setter: the id is generated automatically
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        validateTitle(title);
        this.title = title.trim();
    }

    public boolean isBorrowed() {
        return borrowed;                      // no public setter: use markBorrowed()/markReturned()
    }

    public static int getTotalItemsCreated() {
        return totalItemsCreated;
    }

    // ---- concrete methods shared by all items ----
    public void markBorrowed() {
        this.borrowed = true;
    }

    public void markReturned() {
        this.borrowed = false;
    }

    public void displayInfo() {
        System.out.println(getId() + " | " + getTitle()
                + " | " + getType()
                + " | loan: " + getLoanPeriodDays() + " days"
                + " | " + (isBorrowed() ? "OUT" : "available"));
    }

    // ---- abstract methods (each subclass decides) ----
    public abstract int getLoanPeriodDays();

    public abstract String getType();
}
