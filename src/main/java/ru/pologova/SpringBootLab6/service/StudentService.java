package ru.pologova.SpringBootLab6.service;

import ru.pologova.SpringBootLab6.entity.Student;
import java.util.List;

public interface StudentService {

    List<Student> getAllStudents();

    Student getStudent(int id);

    void saveStudent(Student student);

    void updateStudent(Student student);

    void deleteStudent(int id);
}