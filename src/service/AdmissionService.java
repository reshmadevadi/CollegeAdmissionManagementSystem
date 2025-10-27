package service;

import java.io.FileWriter;
import java.io.PrintWriter;
import java.util.*;
import dao.StudentDAO;
import dao.CourseDAO;
import model.Student;
import model.Course;

public class AdmissionService {

    StudentDAO studentDAO = new StudentDAO();
    CourseDAO courseDAO = new CourseDAO();

    // Generate Merit List CSV
    public void generateMeritList() {
        List<Student> students = studentDAO.getAllStudents();
        students.sort((a, b) -> b.getMarks() - a.getMarks());

        try (PrintWriter writer = new PrintWriter(new FileWriter("merit_list.csv"))) {
            writer.println("Rank,Name,Email,Marks,Preferred Course");
            int rank = 1;
            for (Student s : students) {
                writer.println(rank++ + "," + s.getName() + "," + s.getEmail() + "," + s.getMarks() + "," + s.getCoursePref());
            }
            System.out.println("📄 Merit list generated successfully! (merit_list.csv)");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
