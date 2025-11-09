public class PaymentVisitor implements UniversityMemberVisitor {
    @Override
    public void visit(Student student) {
        System.out.println("Student " + student.getName() + " has no salary");
    }
    @Override
    public void visit(Teacher teacher) {
        int baseSalary = teacher.getBaseSalary();
        int bonusSalary = 0;
        if (teacher.getRating() > 4) {
            bonusSalary = 5000;
        }
        int totalSalary = baseSalary + bonusSalary;
        System.out.println("Teacher " + teacher.getName() + " has a base salary " + baseSalary + " and a bonus " + bonusSalary + " Total is:  " + totalSalary);
    }
    @Override
    public void visit(Director director) {
        int hours = director.getAdditionalHours();
        int bonusSalary = hours * 1000;
        int totalSalary = bonusSalary + director.getBaseSalary();
        System.out.println("Director " + director.getName() + " salary with money of additional hours " + totalSalary);
    }
}
