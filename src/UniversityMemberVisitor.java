public interface UniversityMemberVisitor {
    void visit(Student student);
    void visit(Teacher teacher);
    void visit(Director director);
}
