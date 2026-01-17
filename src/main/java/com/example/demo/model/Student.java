package com.example.demo.model;

public class Student {
    private int id;
    private String name;
    private int age;
    private double gpa;
    private String major;

    public Student(int id, String name, int age, double gpa, String major) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.gpa = gpa;
        this.major = major;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public double getGpa() {
        return gpa;
    }

    public String getMajor() {
        return major;
    }
}