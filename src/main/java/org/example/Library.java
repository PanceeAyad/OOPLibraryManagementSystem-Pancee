package org.example;
import java.util.*;

public class Library {
    private final Map<String, LibraryItem> catalog = new LinkedHashMap<>();   // item id -> item
    private final Map<String, Member> members = new LinkedHashMap<>();       // member id -> member
    private final Set<String> borrowedIds = new LinkedHashSet<>();           // ids currently out (no duplicates)

    public void addItem(LibraryItem item) {
        if (item == null) {
            throw new IllegalArgumentException("Item cannot be null.");
        }
        catalog.put(item.getId(), item);
    }

    public void addMember(Member m) throws LibraryException {
        if (m == null) {
            throw new IllegalArgumentException("Member cannot be null.");
        }
        if (members.containsKey(m.getMemberId())) {
            throw new LibraryException("member " + m.getMemberId() + " already exists");
        }
        members.put(m.getMemberId(), m);
    }

    public void borrowItem(String memberId, String itemId) throws LibraryException {
        Member member = findMember(memberId);
        LibraryItem item = findItem(itemId);

        if (item.isBorrowed()) {
            throw new LibraryException("item " + itemId + " is already out");
        }
        if (!member.canBorrowMore()) {
            throw new LibraryException("member " + memberId + " reached the limit of "
                    + member.getMaxAllowed() + " items");
        }

        item.markBorrowed();
        member.addBorrowedItem(item);
        borrowedIds.add(itemId);
    }

    public void returnItem(String memberId, String itemId) throws LibraryException {
        Member member = findMember(memberId);
        LibraryItem item = findItem(itemId);

        if (!member.hasBorrowed(item)) {
            throw new LibraryException("member " + memberId + " did not borrow item " + itemId);
        }

        item.markReturned();
        member.removeBorrowedItem(item);
        borrowedIds.remove(itemId);
    }

    // Polymorphism: same call, different behaviour for Book / Magazine / DVD. No instanceof here.
    public void listCatalog() {
        if (catalog.isEmpty()) {
            System.out.println("The catalog is empty.");
            return;
        }
        for (LibraryItem item : catalog.values()) {
            item.displayInfo();
        }
    }

    public void printReport() {
        Map<String, Integer> countByType = new LinkedHashMap<>();
        for (LibraryItem item : catalog.values()) {
            countByType.merge(item.getType(), 1, Integer::sum);
        }

        System.out.println("---------- REPORT ----------");
        System.out.println("Total items   : " + catalog.size());
        System.out.println("Currently out : " + borrowedIds.size());
        System.out.println("Borrowed ids  : " + borrowedIds);
        System.out.println("Items by type : " + countByType);
        System.out.println("Total created : " + LibraryItem.getTotalItemsCreated());
        System.out.println("----------------------------");
    }

    // ---- Bonus ----
    public void searchByTitle(String keyword) {
        boolean found = false;
        for (LibraryItem item : catalog.values()) {
            if (item.getTitle().toLowerCase().contains(keyword.toLowerCase())) {
                item.displayInfo();
                found = true;
            }
        }
        if (!found) {
            System.out.println("No items match \"" + keyword + "\".");
        }
    }

    public void listAvailable() {
        boolean found = false;
        for (LibraryItem item : catalog.values()) {
            if (!item.isBorrowed()) {
                item.displayInfo();
                found = true;
            }
        }
        if (!found) {
            System.out.println("No available items right now.");
        }
    }

    // ---- private helpers ----
    private Member findMember(String memberId) throws LibraryException {
        Member member = members.get(memberId);
        if (member == null) {
            throw new LibraryException("member " + memberId + " does not exist");
        }
        return member;
    }

    private LibraryItem findItem(String itemId) throws LibraryException {
        LibraryItem item = catalog.get(itemId);
        if (item == null) {
            throw new LibraryException("item " + itemId + " does not exist");
        }
        return item;}
}
