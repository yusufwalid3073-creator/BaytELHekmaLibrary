package classes.libraryItem;

public abstract class LibraryItem {
    private int catalogueID;
    private String title;
    private final String typeName;
    private final double lateFee;
    private int currentBorrowerMemberId;

    public LibraryItem(int catalogueID, String title, String typeName, double lateFee) {
        setCatalogueID(catalogueID);
        setTitle(title);
        this.typeName = typeName;
        this.lateFee = lateFee;
        currentBorrowerMemberId = 0;

    }


    public int getCatalogueID() {
        return catalogueID;
    }

    private void setCatalogueID(int catalogueID) {
        if (catalogueID > 0) {
            this.catalogueID = catalogueID;
        }

    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        if (!title.isBlank()) {
            this.title = title;
        }
    }

    public String getTypeName() {
        return typeName;
    }












    public boolean isAvailable() {
        if (currentBorrowerMemberId == 0) {
            return true;
        } else return false;
    }

    public boolean borrowBy(int memberID) {

        if (isAvailable() && memberID > 0) {
            currentBorrowerMemberId = memberID;
            return true;
        } else return false;
    }

    public boolean returnBy(int memberID) {
        if (currentBorrowerMemberId == memberID && currentBorrowerMemberId != 0) {
            currentBorrowerMemberId = 0;
            return true;
        } else return false;

    }

    public double calculateLateFee(int daysLate) {
        return daysLate * lateFee;
    }

    public abstract String getExtraDetail();

    public String availability() {
        if (isAvailable()) {
            return "It's available";
        } else return "Its's borrowed  with someone which ID is " + currentBorrowerMemberId;
    }

    public String getSummary() {

        return "The type of this item is " + typeName + " with ID : " + catalogueID + " , Title : " + getTitle() + " and Extra Detail " + getExtraDetail() + " and availability  : " + availability();
    }

}
