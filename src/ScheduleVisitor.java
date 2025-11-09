public class ScheduleVisitor implements UniversityMemberVisitor {
    @Override
    public void visit(Student student) {
        System.out.println("Student " + student.getName() + " attends 3 classes today");
    }
    @Override
    public void visit(Teacher teacher) {
        System.out.println("Teacher " + teacher.getName() + " teaches 2 subjects today");
    }
    @Override
    public void visit(Director director) {
        System.out.println("Director " + director.getName() + " has 2 meetings scheduled");
    }
}
