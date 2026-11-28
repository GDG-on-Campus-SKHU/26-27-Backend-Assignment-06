package com.example.demo.domain.book.dto;

import com.example.demo.domain.book.domain.Genre;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record BookSaveRequestDto(
        @NotNull(message = "작가 ID를 입력해주세요.")
        @Positive(message = "작가 ID는 양수여야 합니다.")
        Long authorId,

        @NotBlank(message = "책 제목을 입력해주세요.")
        String title,

        @NotBlank(message = "책 장르를 입력해주세요. 확인하기 어려운 경우, 미상으로 적어주세요.")
        Genre genre
) {
}
