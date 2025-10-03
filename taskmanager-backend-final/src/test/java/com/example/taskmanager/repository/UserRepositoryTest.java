// src/test/java/com/example/taskmanager/repository/UserRepositoryTest.java
package com.example.taskmanager.repository;

import com.example.taskmanager.model.User;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class UserRepositoryTest {

    @Autowired
    private UserRepository userRepository;

    @Test
    void testFindByUsername() {
        User user = User.builder()
                .username("testuser")
                .email("test@example.com")
                .password("password")
                .build();

        userRepository.save(user);

        assertThat(userRepository.findByUsername("testuser")).isPresent();
    }
}
