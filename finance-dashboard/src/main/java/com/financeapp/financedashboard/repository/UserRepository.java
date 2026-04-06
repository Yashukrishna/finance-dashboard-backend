package com.financeapp.financedashboard.repository;



import org.springframework.data.jpa.repository.JpaRepository;

import com.financeapp.financedashboard.model.User;


public interface UserRepository extends JpaRepository<User, Long> {
}
