package com.example.movie_review;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping; // 추가된 녀석
import org.springframework.web.bind.annotation.RestController; // 추가된 녀석
import com.example.movie_review.entity.MovieReview;       // 1. 이게 추가됨
import com.example.movie_review.repository.MovieReviewRepository; // 2. 이것도 추가됨
import org.springframework.boot.CommandLineRunner;        // 3. 이것도!
import org.springframework.context.annotation.Bean;       // 4. 이것도!
import lombok.RequiredArgsConstructor; // 1. 이게 필요합니다!
import org.springframework.ui.Model; // 2. 이게 필요합니다!

import java.util.List;

@SpringBootApplication
@Controller
@RequiredArgsConstructor // 3. 리포지토리를 자동으로 연결해주는 마법

//@RestController // 화면에 글자 출력
public class MovieReviewApplication {

    private final MovieReviewRepository repository; //4.창고지기용

    public static void main(String[] args) {
        SpringApplication.run(MovieReviewApplication.class, args);
    }

    //
    @GetMapping("/")//HTTP Get Method에 해당하는 단축 표현으로 서버의 리소스를 조회할 때 사용
    public String home(Model model) {//5. 데이터를 담을 봉투(Model) 준비

        //창고에서 모든 리뷰 꺼내오기
        List<MovieReview> reviews =repository.findAll();

        //봉투에 "reviews"라는 이름으로 담음
        model.addAttribute("reviews", reviews);

        return "home"; // "templates 폴더에 있는 home.html을 보여줘라" 라는 뜻
        //return "<h1>🍿 내 인생 영화 리뷰, 드디어 시작! 🎬</h1>";
    }

    @Bean // 서버 실행 시 가짜 데이터 추가
    public CommandLineRunner initData(MovieReviewRepository repository) {
        return args -> {
            // 가짜 데이터 1번
            MovieReview review1 = new MovieReview();
            review1.setTitle("인셉션");
            review1.setContent("인생 최고의 영화.. 꿈속의 꿈!");
            review1.setScore(5);
            repository.save(review1); // 저장!

            // 가짜 데이터 2번
            MovieReview review2 = new MovieReview();
            review2.setTitle("어바웃 타임");

            review2.setContent("사랑스러운 영화입니다.");
            review2.setScore(4);
            repository.save(review2); // 저장!

            System.out.println("✅ 테스트용 데이터 2개 저장 완료!");
        };
    }
}


