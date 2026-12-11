package classes.libraryItem;

public class Magazine extends LibraryItem {
    private int issue;
    public Magazine(int catalogueID,String title,int issue){
        super(catalogueID,title,Magazine.class.getSimpleName(),0.25);
        setIssue(issue);
    }

    public int getIssue() {
        return issue;
    }

    public void setIssue(int issue) {
        if (issue>0) {
            this.issue = issue;
        }
    }

    @Override
    public String getExtraDetail(){
        return "Issue : "+getIssue();
    }
}
