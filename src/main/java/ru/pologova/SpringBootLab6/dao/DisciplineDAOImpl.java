package ru.pologova.SpringBootLab6.dao;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import ru.pologova.SpringBootLab6.entity.Discipline;

import java.util.List;

@Repository
public class DisciplineDAOImpl implements DisciplineDAO {

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public List<Discipline> getAllDisciplines() {
        return entityManager
                .createQuery("FROM Discipline", Discipline.class)
                .getResultList();
    }

    @Override
    public Discipline getDiscipline(int id) {
        return entityManager.find(Discipline.class, id);
    }

    @Override
    @Transactional
    public void saveDiscipline(Discipline discipline) {
        entityManager.persist(discipline);
    }

    @Override
    @Transactional
    public void updateDiscipline(Discipline discipline) {
        entityManager.merge(discipline);
    }

    @Override
    @Transactional
    public void deleteDiscipline(int id) {
        Discipline discipline =
                entityManager.find(Discipline.class, id);

        if (discipline != null) {
            entityManager.remove(discipline);
        }
    }
}