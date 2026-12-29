package ru.pologova.SpringBootLab6.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import ru.pologova.SpringBootLab6.entity.Student;
import ru.pologova.SpringBootLab6.service.StudentService;

import java.util.List;

@RestController
@RequestMapping("/api/students")
public class MyController {

    private final StudentService studentService;

    public MyController(StudentService studentService) {
        this.studentService = studentService;
    }

    // Получение всех студентов
    @GetMapping
    public List<Student> getAllStudents() {
        return studentService.getAllStudents();
    }

    // Получение студента по ID
    @GetMapping("/{id}")
    public ResponseEntity<Student> getStudent(
            @PathVariable int id) {

        Student student = studentService.getStudent(id);

        if (student == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(student);
    }

    // Добавление студента
    @PostMapping
    public ResponseEntity<String> saveStudent(
            @RequestBody Student student) {

        studentService.saveStudent(student);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body("Студент успешно добавлен");
    }

    // Изменение студента
    @PutMapping
    public ResponseEntity<String> updateStudent(
            @RequestBody Student student) {

        if (studentService.getStudent(student.getId()) == null) {
            return ResponseEntity.notFound().build();
        }

        studentService.updateStudent(student);

        return ResponseEntity.ok(
                "Данные студента успешно обновлены"
        );
    }

    // Удаление студента
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteStudent(
            @PathVariable int id) {

        if (studentService.getStudent(id) == null) {
            return ResponseEntity.notFound().build();
        }

        studentService.deleteStudent(id);

        return ResponseEntity.ok(
                "Студент успешно удалён"
        );
    }
}