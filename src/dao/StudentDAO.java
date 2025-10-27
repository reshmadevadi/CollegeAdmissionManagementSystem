package dao;

import java.sql.*;
import java.util.*;
import model.Student;

public class StudentDAO {

    // Add a new student
    public void addStudent(Student s) {
        try (Connection con = DBConnection.getConnection()) {
            String sql = "INSERT INTO Students (name, email, marks, course_pref) VALUES (?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, s.getName());
            ps.setString(2, s.getEmail());
            ps.setInt(3, s.getMarks());
            ps.setString(4, s.getCoursePref());
            ps.executeUpdate();
            System.out.println("✅ Student registered successfully!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Fetch all students
    public List<Student> getAllStudents() {
        List<Student> list = new ArrayList<>();
        try (Connection con = DBConnection.getConnection()) {
            String sql = "SELECT * FROM Students";
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql);

            while (rs.next()) {
                Student s = new Student();
                s.setId(rs.getInt("student_id"));
                s.setName(rs.getString("name"));
                s.setEmail(rs.getString("email"));
                s.setMarks(rs.getInt("marks"));
                s.setCoursePref(rs.getString("course_pref"));
                list.add(s);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }
}
