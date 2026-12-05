package com.umer.germanvacabularyenhancer.repository;

import com.umer.germanvacabularyenhancer.model.Level;
import com.umer.germanvacabularyenhancer.model.Word;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface WordRepository extends JpaRepository<Word, Long> {
    List<Word> findAllByLevel(Level level);

}
