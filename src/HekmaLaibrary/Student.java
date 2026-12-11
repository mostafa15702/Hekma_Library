package HekmaLaibrary;

public class Student extends Member{
    private int grade ;

    public Student(int membershipId, String name, int grade) {
        super(membershipId, name, "Student", 3);
        if (grade <1 || grade > 12){
            throw new IllegalArgumentException("invalid grade");
        }
        this.grade = grade;
    }

    public int getGrade() {
        return grade;
    }
    @Override
    public  String getExtraDetail(){
        return String.valueOf( getGrade());
    }
}
