package com.example.wordbook.entity;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class Word {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String korean;

    @Column(nullable = false)
    private String myanmar;

    private String english;
    private String category;
    private String exampleSentence;
    private boolean memorized;

    @OneToMany(mappedBy = "word", cascade = CascadeType.REMOVE)
    private List<Comment> comments = new ArrayList<>();
}