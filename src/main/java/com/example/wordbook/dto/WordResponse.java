package com.example.wordbook.dto;

import com.example.wordbook.entity.Word;

public record WordResponse(Long id, String korean, String myanmar, String english,
                           String category, String exampleSentence, boolean memorized) {

    public static WordResponse from(Word w) {
        return new WordResponse(w.getId(), w.getKorean(), w.getMyanmar(), w.getEnglish(),
                w.getCategory(), w.getExampleSentence(), w.isMemorized());
    }
}
