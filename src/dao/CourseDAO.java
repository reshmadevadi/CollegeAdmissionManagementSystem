package dao;

import java.sql.*;
import java.util.*;
import model.Course;

public class CourseDAO {

    // Fetch all courses
    public List<Course> getAllCourses() {
        List<Course> list = new ArrayList<>();
        try (Connection con = DBConnection.getConnection()) {
            String sql = "SELECT * FROM Courses";
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql);

            while (rs.next()) {
                Course c = new Course();
                c.setId(rs.getInt("course_id"));
                c.setName(rs.getString("course_name"));
                c.setCutoff(rs.getInt("cutoff_marks"));
                list.add(c);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    // Add a new course
    public void addCourse(Course c) {
        try (Connection con = DBConnection.getConnection()) {
            String sql = "INSERT INTO Courses (course_name, cutoff_marks) VALUES (?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, c.getName());
            ps.setInt(2, c.getCutoff());
            ps.executeUpdate();
            System.out.println("✅ Course added successfully!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
