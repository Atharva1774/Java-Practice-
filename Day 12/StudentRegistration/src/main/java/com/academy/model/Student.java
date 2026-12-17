package com.academy.model;

public class Student {
    private final int id;
    private final String fullName;
    private final String email;
    private final int age;
    private final String course;

    public Student(int id, String fullName, String email, int age, String course) {
        this.id = id;
        this.fullName = fullName;
        this.email = email;
        this.age = age;
        this.course = course;
    }

    public int getId() { return id; }
    public String getFullName() { return fullName; }
    public String getEmail() { return email; }
    public int getAge() { return age; }
    public String getCourse() { return course; }
}
