Overview
This Java program models university roles—Student, Teacher, and Director—using object-oriented principles and applies the Visitor design pattern to handle different operations without modifying the classes themselves.

Class Structure
Student, Teacher, and Director classes each implement the UniversityMember interface, which requires an accept method for visitors.

Each class holds specific data:(e.g., gpa for students, rating and baseSalary for teachers, department, additionalHours, and baseSalary for directors).

Visitor Pattern Implementation
The UniversityMemberVisitor interface allows new operations to be added easily.

Three concrete visitors are provided:

PaymentVisitor: Prints salary info, applying bonuses for teachers with high ratings and directors based on extra hours.

PerformanceVisitor: Evaluates members' performance (uses GPA, rating, extra hours).

ScheduleVisitor: Shows today's schedule for each member type.

Main Class Usage
The main method creates sample instances for each member type.

For each visitor (Payment, Schedule, Performance), it iterates over the members and prints relevant information.

Advantages
The Visitor pattern allows extending functionality (such as adding new types of reports) without changing the core class implementations.

It simplifies maintenance and supports open/closed principle: new operations can be added as visitors without altering the university member classes.

Example Output Explanation
Salary Visitor: Shows salary details, including any bonuses for teachers and directors.

Schedule Visitor: Lists daily activities for each member.

Performance Visitor: Assesses the performance of students (by GPA), teachers (feedback), and directors (work dedication).
