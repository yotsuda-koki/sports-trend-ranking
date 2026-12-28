package com.example.sportstrend.repository;

import com.example.sportstrend.domain.Role;
import com.example.sportstrend.domain.User;
import jakarta.persistence.EntityManager;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@Transactional
class UserRepositoryTest {

    @Autowired
    UserRepository userRepository;

    @Autowired
    EntityManager entityManager;

    @Test
    @DisplayName("保存したユーザーをメールアドレスで取得できる")
    void findByEmail_returnsSavedUser(){
        userRepository.saveAndFlush(
                new User("test@example.com", "dummy-hash", "テスト", Role.USER));
        entityManager.clear();

        User found = userRepository.findByEmail("test@example.com").orElseThrow();

        assertThat(found.getId()).isNotNull();
        assertThat(found.getRole()).isEqualTo(Role.USER);
    }
}
