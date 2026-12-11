package HekmaLaibrary;

public class Teacher extends Member{
    private String department ;

    public Teacher(int membershipId, String name,  String department) {
        super(membershipId, name, "Teacher", 5);
        if (department == null){
            throw new IllegalArgumentException("invalid department");
        }
        this.department = department;
    }

    public String getDepartment() {
        return department;
    }
    @Override
    public  String getExtraDetail(){
        return  getDepartment();
    }
}
