package classes.member;

public class Student extends Member{
    private int grade;
public Student(int membershipID,String name,int grade){
    super(membershipID,name,Student.class.getSimpleName(),3);
    setGrade(grade);
}

    public int getGrade() {

        return grade;
    }

    public void setGrade(int grade) {
        if (grade>0&&grade<=12) {
            this.grade = grade;
        }
    }

    @Override
    public String getExtraDetail() {
        return "Grade "+getGrade();
    }
}
