package com.gdg.movie_aws.domain.user.dto;

import com.gdg.movie_aws.domain.user.entity.User;
import lombok.Builder;

@Builder
public record UserInfoResponseDto(
        Long id,
        String name,
        Integer age
) {
    public static UserInfoResponseDto from(User user) { // from(): 객체를 응답용 DTO로 바꿔주는 메서드
        return UserInfoResponseDto.builder()
                .id(user.getId())
                .name(user.getName())
                .age(user.getAge())
                .build();
    }
}
