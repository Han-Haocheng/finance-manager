package org.hanhaocheng.finance.repository;

import org.hanhaocheng.finance.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Integer> {

    @Query("from User where username = :username or email = :username or phone = username")
    Optional<User> findByUsername(String username);


    boolean existsByUsername(String username);
}
