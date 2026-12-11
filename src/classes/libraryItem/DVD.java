package classes.libraryItem;

public class DVD extends LibraryItem {
    private int duration;
    public DVD(int catalogueID,String title,int duration){
        super(catalogueID,title,DVD.class.getSimpleName(),1.00);
        setDuration(duration);
    }

    public int getDuration() {
        return duration;
    }

    public void setDuration(int duration) {
        if (duration>0) {
            this.duration = duration;
        }
    }

    @Override
  public String getExtraDetail(){
        return "Duration : "+getDuration()+" minutes";
    }
}
