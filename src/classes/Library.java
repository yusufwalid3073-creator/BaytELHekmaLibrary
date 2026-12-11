package classes;

import classes.libraryItem.LibraryItem;
import classes.member.Member;

public class Library {
    private final int memebersNumber = 10;
    private final int libraryItemsNumber = 10;
    private final Member[] members = new Member[memebersNumber];
    private final LibraryItem[] libraryItems = new LibraryItem[libraryItemsNumber];
    private int membersCount = 0;
    private int itemsCount = 0;


    // ---------registering---------
    public boolean addItem(LibraryItem item) {
        boolean flag = false;
        if (itemsCount < libraryItemsNumber) {//check available space
            if (findItemID(item.getCatalogueID()) == null) { // check unique ID
                libraryItems[itemsCount] = item;
                flag = true;

                itemsCount++;
                System.out.println(item.getTypeName() + " added");
            } else {
                System.out.println("sorry this ID is already exist");

            }
        } else {
            System.out.println("sorry the storage is completed");

        }
        return flag;
    }
//System.out.println( member.getTypeMemberName()+" "+member.getName()+" can't hold more than "+member.getBorrowingLimit()+" items");
    public boolean registerMember(Member member) {
        boolean flag = false;
        if (membersCount < memebersNumber) {
            if (findMember(member.getMembershipID()) == null) {
                    members[membersCount] = member;
                    membersCount++;
                    flag = true;
                    System.out.println(member.getTypeMemberName() + " added");

            } else {
                System.out.println("sorry this ID is already exist");
            }
        }else {
            System.out.println("Sorry the Array is Full Now You Can't add another Member ");
        }
        return flag;
    }

    //---------Finding---------
    public LibraryItem findItemID(int id) {
        for (int i = 0; i < libraryItemsNumber; i++) {
            if (libraryItems[i] != null && libraryItems[i].getCatalogueID() == id) {
                return libraryItems[i];
            }
        }
        return null;
    }

    public Member findMember(int id) {

        for (int i = 0; i < memebersNumber; i++) {
            if (members[i] != null && members[i].getMembershipID() == id) {
                return members[i];
            }
        }
        return null;
    }

    //---------Borrowing---------
    public boolean borrowItem(int memberID, int itemID) {
        boolean flag = false;
        Member member = findMember(memberID);
        LibraryItem item = findItemID(itemID);
        if (member != null) {
            if (item != null) {
                if (member.canBorrow()) {
                    if (item.borrowBy(memberID)) {
                        member.addBorrowed();
                        flag = true;
                        System.out.println("borrow is done");
                    } else {
                        System.out.println("sorry the item is already booked by someone");
                    }
                } else System.out.println("sorry you can't borrow more than " + member.getBorrowingLimit() + " items");

            } else {
                System.out.println("sorry this item is not exist");
            }
        } else {
            System.out.println("sorry the member is not exist");
        }
        return flag;
    }

    public double returnItem(int memberID, int itemID, int daysLate) {
        double lateFee = -1;
        LibraryItem item = findItemID(itemID);
        Member member = findMember(memberID);
        if (member != null) {
            if (item != null) {
                if (daysLate >= 0) {
                        if (item.returnBy(memberID)) {
                            lateFee = item.calculateLateFee(daysLate);
                            member.removeBorrowed();
                            System.out.println("return is done Your Late Fee is "+lateFee+" EGP");
                        }
                     else {
                        System.out.println("this item is not borrow by " + member.getName());
                    }
                } else {
                    System.out.println("wrong days late it can't be negative");
                }
            } else {
                System.out.println("sorry this Item is not exist");
            }
        } else {
            System.out.println("sorry the member is not exist");
        }


        return lateFee;
    }

    //---------displayDetails---------
    public void displayItems() {
        boolean flag =false;
        for (int i = 0; i < libraryItemsNumber; i++) {
            if (libraryItems[i] != null) {
                System.out.println(libraryItems[i].getSummary());
                flag=true;
            }

        }
        if (!flag){
            System.out.println("No Item Registered yet.");
        }
    }

    public void displayMember() {
        boolean flag=false;
        for (int i = 0; i < memebersNumber; i++) {
            if (members[i] != null) {
                System.out.println(members[i].getSummary());
                flag=true;
            }
        }
        if (!flag){
            System.out.println("No Member Registered yet.");
        }

    }


}
