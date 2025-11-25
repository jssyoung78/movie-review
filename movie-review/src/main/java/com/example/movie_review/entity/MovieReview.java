package com.example.movie_review.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.Setter;

@Entity  // 1. 자바한테 "이거 DB 테이블이야!" 라고 알려주는 스티커
@Getter  // 2. 데이터를 꺼낼 수 있게 해주는 마법 (Lombok)
@Setter  // 3. 데이터를 넣을 수 있게 해주는 마법 (Lombok)
public class MovieReview {

    @Id // 4. 주민등록번호처럼 고유한 번호 (PK)
    @GeneratedValue(strategy = GenerationType.IDENTITY) // 5. 번호 자동 증가 (1, 2, 3...)
    private Long id;

    private String title;   // 영화 제목
    private String content; // 리뷰 내용
    private int score;      // 별점 (1~5)
}