package com.example.wordbook.dto;

import com.example.wordbook.entity.Word;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class WordForm {
    private String korean;
    private String myanmar;
    private String english;
    private String category;
    private String exampleSentence;

    public Word toEntity() {
        Word word = new Word();
        applyTo(word);
        return word;
    }

    public void applyTo(Word word) {
        word.setKorean(korean);
        word.setMyanmar(myanmar);
        word.setEnglish(english);
        word.setCategory(category);
        word.setExampleSentence(exampleSentence);
    }
}