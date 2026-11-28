package com.example.demo.domain.book.dto;

import jakarta.validation.constraints.NotBlank;

public record AuthorSaveRequestDto(
        @NotBlank(message = "작가 이름을 입력해주세요.") //refactor: 검증 어노테이션 추가
        String name,
        @NotBlank(message = "작가의 국적을 입력해주세요. 확인하기 어려운 경우, 미상으로 적어주세요.")
        String nationality
) {
}
