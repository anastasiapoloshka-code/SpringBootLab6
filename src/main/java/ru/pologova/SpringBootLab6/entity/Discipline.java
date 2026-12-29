package ru.pologova.SpringBootLab6.entity;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "DISCIPLINES")
public class Discipline {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(name = "name")
    private String name;

    @Column(name = "description")
    private String description;

    @Column(name = "hours")
    private int hours;
}