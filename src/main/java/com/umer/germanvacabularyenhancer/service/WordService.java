package com.umer.germanvacabularyenhancer.service;

import com.umer.germanvacabularyenhancer.model.Level;
import com.umer.germanvacabularyenhancer.model.Word;
import com.umer.germanvacabularyenhancer.repository.WordRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class WordService {

    private final WordRepository wordRepository;

    public WordService(WordRepository wordRepository) {
        this.wordRepository = wordRepository;
    }

    public List<Word> findAll() {
        return wordRepository.findAll();
    }

    public Word save(Word word) {
        return wordRepository.save(word);
    }

    public Word findById(Long id) {
        return wordRepository.findById(id).orElse(null);
    }

    public void deleteById(Long id) {
        wordRepository.deleteById(id);
    }

    public List<Word> findAllByLevel(Level level) {
        return wordRepository.findAllByLevel(level);
    }
}
