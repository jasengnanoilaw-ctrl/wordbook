package com.example.wordbook.service;

import com.example.wordbook.dto.WordForm;
import com.example.wordbook.entity.Comment;
import com.example.wordbook.entity.Word;
import com.example.wordbook.repository.CommentRepository;
import com.example.wordbook.repository.WordRepository;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
public class WordService {

    private final WordRepository wordRepository;
    private final CommentRepository commentRepository;

    @Transactional(readOnly = true)
    public List<Word> search(String keyword) {
        if (keyword == null || keyword.isBlank()) {
            return wordRepository.findAll();
        }
        return wordRepository
                .findByKoreanContainingOrMyanmarContainingOrEnglishContainingIgnoreCase(
                        keyword, keyword, keyword);
    }

    @Transactional(readOnly = true)
    public Word find(Long id) {
        return wordRepository.findById(id).orElseThrow();
    }

    @Transactional(readOnly = true)
    public long total() {
        return wordRepository.count();
    }

    @Transactional(readOnly = true)
    public long memorizedCount() {
        return wordRepository.findAll().stream().filter(Word::isMemorized).count();
    }

    public void create(WordForm form) {
        wordRepository.save(form.toEntity());
    }

    public void update(Long id, WordForm form) {
        form.applyTo(find(id));
    }

    public void delete(Long id) {
        wordRepository.deleteById(id);
    }

    public void toggleMemorized(Long id) {
        Word word = find(id);
        word.setMemorized(!word.isMemorized());
    }

    public void addComment(Long wordId, String content) {
        Comment comment = new Comment();
        comment.setWord(find(wordId));
        comment.setContent(content);
        commentRepository.save(comment);
    }

    public void deleteComment(Long commentId) {
        commentRepository.deleteById(commentId);
    }
}