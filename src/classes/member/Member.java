package classes.member;

public abstract class Member {
    private int membershipID;
    private String name;
    private final String typeMemberName;
    private final int borrowingLimit;
    private int numberOfItemsCurrentlyHeld = 0;

    public Member(int membershipID, String name, String typeMemberName, int borrowingLimit) {
        setMembershipID(membershipID);
        setName(name);
        this.typeMemberName = typeMemberName;
        this.borrowingLimit = borrowingLimit;
    }

    public int getMembershipID() {
        return membershipID;
    }

    private void setMembershipID(int membershipID) {
        if (membershipID > 0) {
            this.membershipID = membershipID;
        }

    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (!name.isBlank()) {
            this.name = name;
        }
    }

    public String getTypeMemberName() {
        return typeMemberName;
    }



    public int getBorrowingLimit() {
        return borrowingLimit;
    }


    public int getNumberOfItemsCurrentlyHeld() {
        return numberOfItemsCurrentlyHeld;
    }




    public boolean canBorrow() {
        if (numberOfItemsCurrentlyHeld >= borrowingLimit) {
            return false;
        } else return true;
    }

    public void addBorrowed() {
        if (canBorrow()) {
            numberOfItemsCurrentlyHeld++;
        }
    }

    public void removeBorrowed() {
        if (numberOfItemsCurrentlyHeld>0){
            numberOfItemsCurrentlyHeld--;
        }
    }
    public abstract String getExtraDetail();
    public String getSummary(){
        return  "the type of Member is : "+typeMemberName+" The ID is : "+membershipID+" His name is : " +getName()+ " the extra detail is  "+getExtraDetail()+" he is holding "+numberOfItemsCurrentlyHeld +"/" +borrowingLimit+" items";
    }
}
