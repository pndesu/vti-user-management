package org.example.user_management_2.repository;

import java.util.List;

import org.example.user_management_2.entity.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface UserRepository extends JpaRepository<User, Integer>, JpaSpecificationExecutor<User>{
  User findByUsername(String username);
  Page<User> findByFirstNameContainingIgnoreCase(String firstName, Pageable pageable);
  Page<User> findByLastNameContainingIgnoreCase(String lastName, Pageable pageable);
  Page<User> findByFirstNameContainingIgnoreCaseAndLastNameContainingIgnoreCase(String firstName, String lastName, Pageable pageable);
}

