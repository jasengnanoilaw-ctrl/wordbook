package com.example.wordbook.repository;

import com.example.wordbook.entity.Word;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface WordRepository extends JpaRepository<Word, Long> {

    List<Word> findByKoreanContainingOrMyanmarContainingOrEnglishContainingIgnoreCase(
            String korean, String myanmar, String english);
}
