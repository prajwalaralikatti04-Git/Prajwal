package com.Student.StudentsMangementSystem.Service;

import java.util.List;
import com.Student.StudentsMangementSystem.Entity.Student;

public interface StudentService {

    List<Student> getAllStudents();

    Student saveStudent(Student student);

    Student getStudentById(Long id);

    void deleteStudentById(Long id);
}
