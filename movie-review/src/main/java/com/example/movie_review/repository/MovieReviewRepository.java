package com.example.movie_review.repository;

import com.example.movie_review.entity.MovieReview;
import org.springframework.data.jpa.repository.JpaRepository;

// JpaRepository<누구를, 식별자타입>
public interface MovieReviewRepository extends JpaRepository<MovieReview, Long> {
    // 아무것도 안 적어도 저장, 조회, 수정, 삭제 기능이 자동으로 생깁니다! (JPA의 위엄)
}