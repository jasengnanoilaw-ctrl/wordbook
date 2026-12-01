package com.example.wordbook.controller;

import com.example.wordbook.dto.WordForm;
import com.example.wordbook.entity.Word;
import com.example.wordbook.repository.WordRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequiredArgsConstructor
public class WordController {

    private final WordRepository wordRepository;

    @GetMapping({"/", "/words"})
    public String list(@RequestParam(name = "keyword", defaultValue = "") String keyword, Model model) {
        var words = keyword.isBlank()
                ? wordRepository.findAll()
                : wordRepository.findByKoreanContainingOrMyanmarContainingOrEnglishContainingIgnoreCase(
                keyword, keyword, keyword);
        var all = wordRepository.findAll();

        model.addAttribute("words", words);
        model.addAttribute("keyword", keyword);
        model.addAttribute("total", all.size());
        model.addAttribute("memorizedCount", all.stream().filter(Word::isMemorized).count());
        return "words/list";
    }

    @GetMapping("/words/new")
    public String newForm() {
        return "words/new";
    }

    @PostMapping("/words")
    public String create(WordForm form) {
        wordRepository.save(form.toEntity());
        return "redirect:/words";
    }

    @GetMapping("/words/{id}/edit")
    public String editForm(@PathVariable("id") Long id, Model model) {
        model.addAttribute("word", wordRepository.findById(id).orElseThrow());
        return "words/edit";
    }

    @PostMapping("/words/{id}/edit")
    public String update(@PathVariable("id") Long id, WordForm form) {
        Word word = wordRepository.findById(id).orElseThrow();
        form.applyTo(word);
        wordRepository.save(word);
        return "redirect:/words";
    }

    @PostMapping("/words/{id}/delete")
    public String delete(@PathVariable("id") Long id) {
        wordRepository.deleteById(id);
        return "redirect:/words";
    }

    @PostMapping("/words/{id}/memorize")
    public String toggleMemorized(@PathVariable("id") Long id) {
        Word word = wordRepository.findById(id).orElseThrow();
        word.setMemorized(!word.isMemorized());
        wordRepository.save(word);
        return "redirect:/words";
    }
}