package com.seshu.student.dao;

import com.seshu.student.model.Student;
import java.util.ArrayList;
import java.util.List;

public class StudentDAO {

    private static final List<Student> students = new ArrayList<>();

    static {
        students.add(new Student(1, "Rahul", "rahul@gmail.com", "Java"));
        students.add(new Student(2, "Priya", "priya@gmail.com", "AWS"));
    }

    public List<Student> getAllStudents() {
        return students;
    }

    public void addStudent(Student student) {
        students.add(student);
    }
}
