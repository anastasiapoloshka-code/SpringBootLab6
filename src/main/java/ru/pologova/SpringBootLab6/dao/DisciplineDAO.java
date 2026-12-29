package ru.pologova.SpringBootLab6.dao;

import ru.pologova.SpringBootLab6.entity.Discipline;
import java.util.List;

public interface DisciplineDAO {

    List<Discipline> getAllDisciplines();

    Discipline getDiscipline(int id);

    void saveDiscipline(Discipline discipline);

    void updateDiscipline(Discipline discipline);

    void deleteDiscipline(int id);
}