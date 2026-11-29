package com.gdg.movie_aws.domain.user.dto;

import com.gdg.movie_aws.domain.movie.dto.MovieInfoResponseDto;
import com.gdg.movie_aws.domain.user.entity.User;
import lombok.Builder;

import java.util.List;

@Builder
public record UserGetResponseDto(
        Long id,
        String name,
        Integer age,
        List<MovieInfoResponseDto> movies
) {
    public static UserGetResponseDto from(User user) {
        return UserGetResponseDto.builder()
                .id(user.getId())
                .name(user.getName())
                .age(user.getAge())
                .movies(user.getMovies()
                        .stream()
                        .map(MovieInfoResponseDto::from)
                        .toList())
                .build();
    }
}
