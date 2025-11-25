package com.example.movie_review;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping; // 추가된 녀석
import org.springframework.web.bind.annotation.RestController; // 추가된 녀석

@SpringBootApplication
@Controller
//@RestController // 화면에 글자 출력
public class MovieReviewApplication {

    public static void main(String[] args) {
        SpringApplication.run(MovieReviewApplication.class, args);
    }

    //
    @GetMapping("/")//HTTP Get Method에 해당하는 단축 표현으로 서버의 리소스를 조회할 때 사용
    public String home() {
        return "home"; // "templates 폴더에 있는 home.html을 보여줘라" 라는 뜻
        //return "<h1>🍿 내 인생 영화 리뷰, 드디어 시작! 🎬</h1>";
    }
}