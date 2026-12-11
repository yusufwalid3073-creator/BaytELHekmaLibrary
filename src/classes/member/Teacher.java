package classes.member;

public class Teacher extends Member {
    private String department;

    public Teacher(int membershipID, String name, String department) {
        super(membershipID, name, Teacher.class.getSimpleName(), 5);
        setDepartment(department);
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        if (!department.isBlank()) {
            this.department = department;
        }

    }

    @Override
    public String getExtraDetail() {
        return "Department : " + getDepartment();
    }
}
