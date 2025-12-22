package com.mysite.sbb;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@Entity
public class Answer {
    @Id  // db table의 pk 로 지정
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(columnDefinition = "TEXT") // field 타입 text로 지정   예시) MYsql --> varchar
    private String content;

    private LocalDateTime createDate;

    // 질문 답변 --> 부모 자식 --> 하나의 질문에 답변이 복수개 --> 답변은 Many --> 질문은 One
    @ManyToOne
    private Question question;



}
