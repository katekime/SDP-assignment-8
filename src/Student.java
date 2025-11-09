public class Student implements UniversityMember{
    private String name;
    private int gpa;
    public Student(String name, int gpa) {
        this.name = name;
        this.gpa = gpa;
    }
    public String getName() {
        return name;
    }
    public int getGpa() {
        return gpa;
    }
    @Override
    public void accept(UniversityMemberVisitor visitor) {
        visitor.visit(this);
    }
}
