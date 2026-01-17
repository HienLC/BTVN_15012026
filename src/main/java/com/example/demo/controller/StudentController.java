package com.example.demo.controller;

import com.example.demo.model.Student;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.*;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    private List<Student> students = Arrays.asList(
            new Student(1, "Lê Chí Hiển", 24, 3.8, "CNTT"),
            new Student(2, "Nguyễn Văn A", 20, 3.1, "Kinh tế"),
            new Student(3, "Trần Thị B", 26, 3.5, "CNTT"),
            new Student(4, "Lê Văn C", 19, 1.8, "Marketing"),
            new Student(5, "Hoàng Thị D", 22, 3.9, "CNTT"),
            new Student(6, "Phạm Văn E", 23, 2.5, "Kinh tế"),
            new Student(7, "Đỗ Thị F", 21, 3.3, "Marketing"),
            new Student(8, "Bùi Văn G", 27, 1.5, "CNTT"),
            new Student(9, "Vũ Thị H", 20, 3.2, "Kinh tế"),
            new Student(10, "Lý Văn I", 22, 2.9, "CNTT"));

    @GetMapping
    public List<Student> getAll() {
        return students;
    }

    @GetMapping("/high-gpa")
    public List<Student> getHighGpa() {
        return students.stream().filter(s -> s.getGpa() >= 3.2).collect(Collectors.toList());
    }

    @GetMapping("/major/cntt")
    public List<Student> getCnttSorted() {
        return students.stream()
                .filter(s -> s.getMajor().equals("CNTT"))
                .sorted(Comparator.comparingDouble(Student::getGpa).reversed())
                .collect(Collectors.toList());
    }
}