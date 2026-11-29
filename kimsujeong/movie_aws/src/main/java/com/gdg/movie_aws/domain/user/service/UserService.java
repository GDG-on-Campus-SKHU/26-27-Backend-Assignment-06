package com.gdg.movie_aws.domain.user.service;

import com.gdg.movie_aws.domain.user.dto.UserGetResponseDto;
import com.gdg.movie_aws.domain.user.dto.UserInfoResponseDto;
import com.gdg.movie_aws.domain.user.dto.UserSaveRequestDto;
import com.gdg.movie_aws.domain.user.dto.UserUpdateRequestDto;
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
public class UserService {

    private final UserRepository userRepository;

    // saveUser
    @Transactional
    public UserInfoResponseDto saveUser(UserSaveRequestDto userSaveRequestDto) {
        User user = User.builder()
                .name(userSaveRequestDto.name())
                .age(userSaveRequestDto.age())
                .build();

        userRepository.save(user);

        return UserInfoResponseDto.from(user);
    }

    // getUser - 특정 유저를 찾는 작업
    @Transactional(readOnly = true)
    public UserGetResponseDto getUser(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new NotFoundException(ErrorCode.USER_NOT_FOUND));

        return UserGetResponseDto.from(user);
    }

    // updateUser
    @Transactional
    public UserInfoResponseDto updateUser(Long userId, UserUpdateRequestDto userUpdateRequestDto) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new NotFoundException(ErrorCode.USER_NOT_FOUND));

        user.update(userUpdateRequestDto.name(), userUpdateRequestDto.age());

        return UserInfoResponseDto.from(user);
    }

    // deleteUser
    @Transactional
    public void deleteUser(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new NotFoundException(ErrorCode.USER_NOT_FOUND));

        userRepository.delete(user);
    }

    // getAllUser
    @Transactional(readOnly = true)
    public List<UserInfoResponseDto> getAllUser() {
        return userRepository.findAll()
                .stream()
                .map(UserInfoResponseDto::from)
                .toList();
    }
}
