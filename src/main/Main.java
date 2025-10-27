package main;

import java.util.*;
import model.Student;
import dao.StudentDAO;
import dao.CourseDAO;
import model.Course;
import service.AdmissionService;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StudentDAO studentDAO = new StudentDAO();
        CourseDAO courseDAO = new CourseDAO();
        AdmissionService service = new AdmissionService();

        while (true) {
            System.out.println("\n===== 🎓 College Admission Management System =====");
            System.out.println("1. Register Student");
            System.out.println("2. View All Students");
            System.out.println("3. Add Course");
            System.out.println("4. View All Courses");
            System.out.println("5. Generate Merit List");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    Student s = new Student();
                    System.out.print("Enter name: ");
                    s.setName(sc.nextLine());
                    System.out.print("Enter email: ");
                    s.setEmail(sc.nextLine());
                    System.out.print("Enter marks: ");
                    s.setMarks(sc.nextInt());
                    sc.nextLine();
                    System.out.print("Enter preferred course: ");
                    s.setCoursePref(sc.nextLine());
                    studentDAO.addStudent(s);
                    break;

                case 2:
                    for (Student st : studentDAO.getAllStudents()) {
                        System.out.println(st);
                    }
                    break;

                case 3:
                    Course c = new Course();
                    System.out.print("Enter course name: ");
                    c.setName(sc.nextLine());
                    System.out.print("Enter cutoff marks: ");
                    c.setCutoff(sc.nextInt());
                    courseDAO.addCourse(c);
                    break;

                case 4:
                    for (Course course : courseDAO.getAllCourses()) {
                        System.out.println(course);
                    }
                    break;

                case 5:
                    service.generateMeritList();
                    break;

                case 6:
                    System.out.println("👋 Exiting program...");
                    System.exit(0);
                    break;

                default:
                    System.out.println("❌ Invalid choice!");
            }
        }
    }
}
