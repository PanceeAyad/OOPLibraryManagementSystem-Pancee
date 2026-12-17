package org.example;
import java.util.*;
public class Member  {
    private String memberID;
    private String name;
    private int maxAllowed;
    private final List<LibraryItem> borrowedItems=new ArrayList<>();

    public Member(String memberID,String name,int maxAllowed){
        setMemberId(memberID);
        setName(name);
        setMaxAllowed(maxAllowed);
    }

    public String getMemberId() {
        return memberID;
    }

    public void setMemberId(String memberID) {
        if(memberID==null||memberID.trim().isEmpty()){
            throw new IllegalArgumentException("Member is can not be empty");
        }
        this.memberID = memberID.trim();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {

        if(name==null|| name.trim().isEmpty()){
            throw new IllegalArgumentException("Name cannot be empty");
        }

        this.name = name.trim();
    }

    public int getMaxAllowed() {
        return maxAllowed;
    }

    public void setMaxAllowed(int maxAllowed) {
        if(maxAllowed<=0){
            throw new IllegalArgumentException("Max allowed must be a positive number");
        }
        this.maxAllowed = maxAllowed;
    }

    public List<LibraryItem> getBorrowedItems() {
        return Collections.unmodifiableList(borrowedItems);
    }
    public int getBorrowCount(){
        return borrowedItems.size();
    }
    public boolean canBorrowMore(){
        return borrowedItems.size()<maxAllowed;
    }
    public boolean hasBorrowed(LibraryItem item){
        return borrowedItems.contains(item);
    }
    public void addBorrowedItem(LibraryItem item){
        borrowedItems.add(item);
    }
    public void removeBorrowedItem(LibraryItem item){
        borrowedItems.remove(item);
    }
}
