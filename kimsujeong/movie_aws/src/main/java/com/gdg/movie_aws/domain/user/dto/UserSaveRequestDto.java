package com.gdg.movie_aws.domain.user.dto;

import jakarta.validation.constraints.NotBlank;

public record UserSaveRequestDto(
        @NotBlank(message = "이름은 필수입니다.")
        String name,

        Integer age
) {
}
