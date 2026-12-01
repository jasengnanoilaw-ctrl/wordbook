package com.example.wordbook.controller;

import com.example.wordbook.entity.Word;
import com.example.wordbook.repository.WordRepository;
import java.util.ArrayList;
import java.util.Collections;
import java.util.stream.Collectors;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequiredArgsConstructor
public class QuizController {

    private final WordRepository wordRepository;

    @GetMapping("/quiz")
    public String quiz(Model model) {
        ArrayList<Word> words = wordRepository.findAll().stream()
                .filter(w -> w.getEnglish() != null && !w.getEnglish().isBlank())
                .collect(Collectors.toCollection(ArrayList::new));

        boolean ready = words.size() >= 4;
        model.addAttribute("ready", ready);

        if (ready) {
            Collections.shuffle(words);
            Word question = words.get(0);
            var choices = new ArrayList<>(words.subList(0, 4));
            Collections.shuffle(choices);
            model.addAttribute("question", question);
            model.addAttribute("choices", choices);
        }
        return "words/quiz";
    }

    @PostMapping("/quiz")
    public String check(@RequestParam("id") Long id,
                        @RequestParam("answer") String answer,
                        Model model) {
        Word word = wordRepository.findById(id).orElseThrow();
        model.addAttribute("word", word);
        model.addAttribute("correct", answer.equals(word.getEnglish()));
        return "words/result";
    }
}