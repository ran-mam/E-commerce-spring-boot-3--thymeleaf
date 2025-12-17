package com.backend.mam.repository;

import java.util.List;

import com.backend.mam.model.UserRole;
import org.springframework.data.jpa.repository.JpaRepository;

import com.backend.mam.model.User;

public interface UserRepository extends JpaRepository<User, Integer> {

	public User findByEmail(String email);

	public List<User> findByRole(UserRole role);

	public User findByResetToken(String token);

	public Boolean existsByEmail(String email);
}
