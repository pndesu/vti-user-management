package org.example.user_management_2.service;

import java.util.*;

import org.example.user_management_2.dto.CreateUserRequest;
import org.example.user_management_2.dto.UpdateUserRequest;
import org.example.user_management_2.dto.UserFilter;
import org.example.user_management_2.dto.UserFilterV2;
import org.example.user_management_2.entity.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface IUserService{
  // List<User> get();
  Page<User> getUsers(Pageable pageable);
  User create(CreateUserRequest user);
  User getById(Integer id);
  Page<User> getByFirstName(String firstName, Pageable pageable);
  Page<User> getByLastName(String lastName, Pageable pageable);
  List<User> findAllById(List<Integer> ids);
  Page<User> getByName(String firstName, String lastName, Pageable pageable);
  User update(Integer id, UpdateUserRequest updateUserRequest);
  Boolean delete(Integer id);
  Page<User> search(UserFilter userFilter, Pageable pageable);
  Page<User> searchv2(UserFilterV2 userFilter, Pageable pageable);
}
