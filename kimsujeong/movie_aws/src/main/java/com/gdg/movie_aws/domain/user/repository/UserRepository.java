package com.gdg.movie_aws.domain.user.repository;

import com.gdg.movie_aws.domain.user.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
}
