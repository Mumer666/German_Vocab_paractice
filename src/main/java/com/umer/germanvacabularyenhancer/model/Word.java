package com.umer.germanvacabularyenhancer.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Entity
@Table(name = "words")
public class Word {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @NotBlank
    @Column(nullable = false)
    private String english;

    @NotBlank
    @Column(nullable = false)
    private String german;

    @NotNull
    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private Level level;

    public long getId() {
        return id;
    }

    public String getEnglish() {
        return english;
    }

    public String getGerman() {
        return german;
    }

    public Level getLevel() {
        return level;
    }

    public void setId(long id) {
        this.id = id;
    }

    public void setEnglish(String english) {
        this.english = english;
    }

    public void setGerman(String german) {
        this.german = german;
    }

    public void setLevel(Level level) {
        this.level = level;
    }
}
