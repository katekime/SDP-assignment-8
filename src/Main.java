public class Main{
    public static void main(String[] args){
        UniversityMember[] members = {
                new Student("Adilek", 4),
                new Teacher("Temirgaly Dinmukhammed",5,500000),
                new Director("Nursultan", "school of engineering", 8, 5000000),
        };

        UniversityMemberVisitor salary = new PaymentVisitor();
        UniversityMemberVisitor schedule = new ScheduleVisitor();
        UniversityMemberVisitor perfomance = new PerfomanceVisitor();

        System.out.println("Salary Visitor");
        for (UniversityMember m : members) m.accept(salary);

        System.out.println("Schedule Visitor");
        for (UniversityMember m : members) m.accept(schedule);

        System.out.println("Performance Visitor");
        for (UniversityMember m : members) m.accept(perfomance);
    }
}