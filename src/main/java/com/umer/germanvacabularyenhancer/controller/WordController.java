package com.umer.germanvacabularyenhancer.controller;


import com.umer.germanvacabularyenhancer.model.Level;
import com.umer.germanvacabularyenhancer.model.Word;
import com.umer.germanvacabularyenhancer.service.WordService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/words")
public class WordController {

    private final WordService wordService;

    @Autowired
    public WordController(WordService wordService) {
        this.wordService = wordService;
    }



    @GetMapping
    public List<Word> findAllByLevel(@RequestParam Level level) {
        return wordService.findAllByLevel(level);
    }

    @PostMapping
    public Word save(@Valid @RequestBody Word word) {
        return wordService.save(word);
    }

    @DeleteMapping
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        wordService.deleteById(id);
        return ResponseEntity.noContent().build();
    }

}
