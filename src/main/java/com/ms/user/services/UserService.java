package com.ms.user.services;

import com.ms.user.dtos.records.requests.UserRecordRequestDTO;
import com.ms.user.entities.UserEntity;
import com.ms.user.producers.UserProducer;
import com.ms.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@RequiredArgsConstructor
@Service
@Slf4j
public class UserService {

    private final UserRepository userRepository;

    private final UserProducer userProducer;


    @Transactional
    public UserEntity saveUser(UserRecordRequestDTO userRecordRequestDTO) {
        UserEntity userEntity = new UserEntity();
        BeanUtils.copyProperties(userRecordRequestDTO, userEntity);

        userEntity = userRepository.save(userEntity);

        userProducer.publishMessageEmail(userEntity);
        return userEntity;
    }
}
