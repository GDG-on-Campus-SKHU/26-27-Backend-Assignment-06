package com.example.demo.domain.book.dto;

import com.example.demo.domain.book.domain.Genre;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;

public record BookUpdateRequestDto( // NotNull 어노테이션 때문에 부분 수정이 불가해짐. 따라서 수정용 DTO 레코드 추가 생성

        @Positive(message = "작가 ID는 양수여야 합니다.")
        Long authorId,

        @Pattern(
                regexp = ".*\\S.*", // '.' 문자하나, '*' 앞의 표현 반복 가능, '\\S' 공백이 아닌 문자 하나
                message = "책 제목은 공백으로만 입력할 수 없습니다."
        )
        String title,

        Genre genre
) {
}