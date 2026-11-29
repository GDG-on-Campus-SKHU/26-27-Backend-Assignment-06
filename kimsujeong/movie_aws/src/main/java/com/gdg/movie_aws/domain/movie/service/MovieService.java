package com.gdg.movie_aws.domain.movie.service;

import com.gdg.movie_aws.domain.movie.dto.MovieInfoResponseDto;
import com.gdg.movie_aws.domain.movie.dto.MovieSaveRequestDto;
import com.gdg.movie_aws.domain.movie.entity.Movie;
import com.gdg.movie_aws.domain.movie.repository.MovieRepository;
import com.gdg.movie_aws.domain.user.entity.User;
import com.gdg.movie_aws.domain.user.repository.UserRepository;
import com.gdg.movie_aws.global.exception.ErrorCode;
import com.gdg.movie_aws.global.exception.NotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MovieService {

    private final MovieRepository movieRepository;
    private final UserRepository userRepository;

    // saveMovie
    @Transactional
    public MovieInfoResponseDto saveMovie(Long userId, MovieSaveRequestDto movieSaveRequestDto) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new NotFoundException(ErrorCode.USER_NOT_FOUND));

        Movie movie = Movie.builder()
                .title(movieSaveRequestDto.title())
                .director(movieSaveRequestDto.director())
                .releaseDate(movieSaveRequestDto.releaseDate())
                .user(user)
                .build();

        movieRepository.save(movie);

        return MovieInfoResponseDto.from(movie);
    }

    // updateMovie
    @Transactional
    public MovieInfoResponseDto updateMovie(Long movieId, MovieSaveRequestDto movieSaveRequestDto) {
        Movie movie = movieRepository.findById(movieId)
                .orElseThrow(() -> new NotFoundException(ErrorCode.MOVIE_NOT_FOUND));

        movie.update(movieSaveRequestDto.title(), movieSaveRequestDto.director(), movieSaveRequestDto.releaseDate());

        return MovieInfoResponseDto.from(movie);
    }

    // deleteMovie
    @Transactional
    public void deleteMovie(Long movieId) {
        Movie movie = movieRepository.findById(movieId)
                .orElseThrow(() -> new NotFoundException(ErrorCode.MOVIE_NOT_FOUND));

        movieRepository.delete(movie);
    }

    // getAllMovie
    @Transactional(readOnly = true)
    public List<MovieInfoResponseDto> getAllMovie() {
        return movieRepository.findAll()
                .stream()
                .map(MovieInfoResponseDto::from)
                .toList();
    }
}
