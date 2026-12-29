package ru.pologova.SpringBootLab6.service;

import org.springframework.stereotype.Service;
import ru.pologova.SpringBootLab6.dao.DisciplineDAO;
import ru.pologova.SpringBootLab6.entity.Discipline;

import java.util.List;

@Service
public class DisciplineServiceImpl implements DisciplineService {

    private final DisciplineDAO disciplineDAO;

    public DisciplineServiceImpl(DisciplineDAO disciplineDAO) {
        this.disciplineDAO = disciplineDAO;
    }

    @Override
    public List<Discipline> getAllDisciplines() {
        return disciplineDAO.getAllDisciplines();
    }

    @Override
    public Discipline getDiscipline(int id) {
        return disciplineDAO.getDiscipline(id);
    }

    @Override
    public void saveDiscipline(Discipline discipline) {
        disciplineDAO.saveDiscipline(discipline);
    }
    @Override
    public void updateDiscipline(Discipline discipline) {
        disciplineDAO.updateDiscipline(discipline);
    }

    @Override
    public void deleteDiscipline(int id) {
        disciplineDAO.deleteDiscipline(id);
    }
}

