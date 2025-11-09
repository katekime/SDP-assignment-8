public class Director implements UniversityMember {
    private String name;
    private String department;
    private int baseSalary;
    private int additionalHours;
    public Director(String name, String department, int additionalHours,int baseSalary) {
        this.name = name;
        this.department = department;
        this.additionalHours = additionalHours;
        this.baseSalary = baseSalary;
    }
    public String getName() {
        return name;
    }
    public String getDepartment() {
        return department;
    }
    public int getAdditionalHours() {
        return additionalHours;
    }
    public int getBaseSalary() {
        return baseSalary;
    }
    @Override
    public void accept(UniversityMemberVisitor visitor) {
        visitor.visit(this);
    }
}
