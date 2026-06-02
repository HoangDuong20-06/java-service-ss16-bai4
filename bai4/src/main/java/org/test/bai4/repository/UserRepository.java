package org.test.bai4.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.test.bai4.modal.User;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByUsername(String username);
}
