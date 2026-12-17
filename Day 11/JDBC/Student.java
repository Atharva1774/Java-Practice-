package com.academy.model;

public class Student {
    private int studentId;
    private String fullName;
    private String email;
    private String phone;
    private int age;
    private int courseId;

    public Student() { }

    public Student(int studentId, String fullName, String email,
                   String phone, int age, int courseId) {
        this.studentId = studentId;
        this.fullName = fullName;
        this.email = email;
        this.phone = phone;
        this.age = age;
        this.courseId = courseId;
    }

    public int getStudentId()        { return studentId; }
    public void setStudentId(int studentId) { this.studentId = studentId; }

    public String getFullName()      { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }

    public String getEmail()         { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPhone()         { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public int getAge()              { return age; }
    public void setAge(int age)      { this.age = age; }

    public int getCourseId()         { return courseId; }
    public void setCourseId(int courseId) { this.courseId = courseId; }

    @Override
    public String toString() {
        return String.format("%-6d %-18s %-26s %-12s %-4d %-6d",
                studentId, fullName, email, phone, age, courseId);
    }
}
