package com.gdg.movie_aws.domain.movie.repository;

import com.gdg.movie_aws.domain.movie.entity.Movie;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MovieRepository extends JpaRepository<Movie, Long> {
}
