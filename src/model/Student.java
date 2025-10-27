package model;

public class Student {
    private int id;
    private String name;
    private String email;
    private int marks;
    private String coursePref;

    public Student() {}

    public Student(int id, String name, String email, int marks, String coursePref) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.marks = marks;
        this.coursePref = coursePref;
    }

    // Getters and Setters
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }

    public int getMarks() {
        return marks;
    }
    public void setMarks(int marks) {
        this.marks = marks;
    }

    public String getCoursePref() {
        return coursePref;
    }
    public void setCoursePref(String coursePref) {
        this.coursePref = coursePref;
    }

    @Override
    public String toString() {
        return "Student [ID=" + id + ", Name=" + name + ", Email=" + email + 
               ", Marks=" + marks + ", Preferred Course=" + coursePref + "]";
    }
}
