public class PerfomanceVisitor implements UniversityMemberVisitor {
    @Override
    public void visit(Student student) {
        if(student.getGpa() > 3.8) {
            System.out.println("Student " + student.getName() + " is performing very well and attends almost all lectures");
        }
        else {
            System.out.println("Student " + student.getName() + " is performing well, but not fully");
        }
    }
    @Override
    public void visit(Teacher teacher) {
        System.out.println("Teacher " + teacher.getName() + " has excellent teaching feedback");
    }
    @Override
    public void visit(Director director) {
        if (director.getAdditionalHours() > 10) {
            System.out.println("Director " + director.getName() + " is highly dedicated and works extra hours");
        } else {
            System.out.println("Director " + director.getName() + " maintains a balanced work schedule");
        }
    }
}
