package com.vinit.Expense_Tracker.repository;

import com.vinit.Expense_Tracker.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepo extends JpaRepository<User, Long> {
}
