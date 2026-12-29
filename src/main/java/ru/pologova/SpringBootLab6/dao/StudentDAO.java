package ru.pologova.SpringBootLab6.dao;

import ru.pologova.SpringBootLab6.entity.Student;

import java.util.List;

public interface StudentDAO {

    List<Student> getAllStudents();

    Student getStudent(int id);

    void saveStudent(Student student);

    void updateStudent(Student student);

    void deleteStudent(int id);
}