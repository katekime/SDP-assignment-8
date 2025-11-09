public class Teacher implements  UniversityMember {
    private String name;
    private int rating;
    private int baseSalary;
    public Teacher(String name,int rating,int baseSalary) {
        this.name = name;
        this.rating = rating;
        this.baseSalary = baseSalary;
    }
    public String getName() {
        return name;
    }
    public int getRating() {
        return rating;
    }
    public int getBaseSalary() {
        return baseSalary;
    }
    @Override
    public void accept(UniversityMemberVisitor visitor) {
        visitor.visit(this);
    }
}
