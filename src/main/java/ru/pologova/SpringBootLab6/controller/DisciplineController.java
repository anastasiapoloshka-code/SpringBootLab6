package ru.pologova.SpringBootLab6.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import ru.pologova.SpringBootLab6.entity.Discipline;
import ru.pologova.SpringBootLab6.service.DisciplineService;

import java.util.List;

@RestController
@RequestMapping("/api/disciplines")
public class DisciplineController {

    private final DisciplineService disciplineService;

    public DisciplineController(DisciplineService disciplineService) {
        this.disciplineService = disciplineService;
    }

    @GetMapping
    public List<Discipline> getAllDisciplines() {
        return disciplineService.getAllDisciplines();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Discipline> getDiscipline(
            @PathVariable int id) {

        Discipline discipline = disciplineService.getDiscipline(id);

        if (discipline == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(discipline);
    }

    @PostMapping
    public ResponseEntity<String> saveDiscipline(
            @RequestBody Discipline discipline) {

        disciplineService.saveDiscipline(discipline);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body("Дисциплина успешно добавлена");
    }

    @PutMapping
    public ResponseEntity<String> updateDiscipline(
            @RequestBody Discipline discipline) {

        if (disciplineService.getDiscipline(discipline.getId()) == null) {
            return ResponseEntity.notFound().build();
        }

        disciplineService.updateDiscipline(discipline);

        return ResponseEntity.ok(
                "Дисциплина успешно обновлена"
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteDiscipline(
            @PathVariable int id) {

        if (disciplineService.getDiscipline(id) == null) {
            return ResponseEntity.notFound().build();
        }

        disciplineService.deleteDiscipline(id);

        return ResponseEntity.ok(
                "Дисциплина успешно удалена"
        );
    }
}