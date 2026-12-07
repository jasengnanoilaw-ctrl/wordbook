package com.example.wordbook.api;

import com.example.wordbook.dto.WordForm;
import com.example.wordbook.dto.WordResponse;
import com.example.wordbook.service.WordService;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/words")
@RequiredArgsConstructor
public class WordApiController {

    private final WordService wordService;

    @GetMapping
    public List<WordResponse> list(@RequestParam(name = "keyword", defaultValue = "") String keyword) {
        return wordService.search(keyword).stream().map(WordResponse::from).toList();
    }

    @GetMapping("/{id}")
    public WordResponse show(@PathVariable("id") Long id) {
        return WordResponse.from(wordService.find(id));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public void create(@RequestBody WordForm form) {
        wordService.create(form);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable("id") Long id) {
        wordService.delete(id);
    }
}
