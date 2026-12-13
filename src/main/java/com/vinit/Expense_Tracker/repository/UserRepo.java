package com.vinit.Expense_Tracker.repository;

import com.vinit.Expense_Tracker.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepo extends JpaRepository<User, Long>
{
    boolean existsByUserName(String username);

    boolean existsByEmail(String email);

    Optional<User> findByUserNameOrEmail(String userName, String email);
}