package com.ms.user.services;

import com.ms.user.dtos.UserRecordRequestDTO;
import com.ms.user.entities.UserEntity;
import com.ms.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
@Slf4j
public class UserService {

    private final UserRepository userRepository;

    public UserEntity saveUser(UserRecordRequestDTO userRecordRequestDTO) {
        UserEntity userEntity = new UserEntity();
        BeanUtils.copyProperties(userRecordRequestDTO, userEntity);
        return userRepository.save(userEntity);
    }
}
