package ru.pologova.SpringBootLab6.service;

import ru.pologova.SpringBootLab6.entity.Discipline;
import java.util.List;

public interface DisciplineService {

    List<Discipline> getAllDisciplines();

    Discipline getDiscipline(int id);

    void saveDiscipline(Discipline discipline);

    void updateDiscipline(Discipline discipline);

    void deleteDiscipline(int id);
}