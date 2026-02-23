package org.example.user_management_2.controller;

import java.util.List;

import org.example.user_management_2.dto.*;
import org.example.user_management_2.entity.User;
import org.example.user_management_2.service.IUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import org.example.user_management_2.common.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/users")
public class UserController {
  private final IUserService userService;

  @GetMapping
  public ResponseEntity<BaseResponse<Page<User>>> getAllUsers(Pageable pageable) {
    Page<User> data = userService.getUsers(pageable);
    BaseResponse<Page<User>> response = new BaseResponse<Page<User>>(data, "Retrieved user information successfully");
    return ResponseEntity.ok(response);
  }

  @GetMapping("/{id}")
  public ResponseEntity<BaseResponse<User>> getUser(@PathVariable Integer id) {
    User data = userService.getById(id); 
    BaseResponse<User> response = new BaseResponse<User>(data, "Retrieved user information successfully");
    return ResponseEntity.ok(response);
  }

  @GetMapping("/first-name")
  public ResponseEntity<BaseResponse<Page<User>>> findByFirstName(@RequestParam String firstName, Pageable pageable) {
    Page<User> data = userService.getByFirstName(firstName, pageable);
    BaseResponse<Page<User>> response = new BaseResponse<Page<User>>(data, "Retrieved user information successfully");
    return ResponseEntity.ok(response);
  }

  @GetMapping("/last-name")
  public ResponseEntity<BaseResponse<Page<User>>> findByLastName(@RequestParam String lastName, Pageable pageable) {
    Page<User> data = userService.getByLastName(lastName, pageable);
    BaseResponse<Page<User>> response = new BaseResponse<Page<User>>(data, "Retrieved user information successfully");
    return ResponseEntity.ok(response);
  }

  @GetMapping("/first-name-and-last-name")
  public ResponseEntity<BaseResponse<Page<User>>> findByName(@RequestParam (required = false) String firstName, @RequestParam (required = false) String lastName, Pageable pageable) {
    Page<User> data = userService.getByName(firstName, lastName, pageable);
    BaseResponse<Page<User>> response = new BaseResponse<Page<User>>(data, "Retrieved user information successfully");
    return ResponseEntity.ok(response);
  }

  @PostMapping
  public ResponseEntity<BaseResponse<User>> createUser(@Valid @RequestBody CreateUserRequest user) {
    User createdUser = userService.create(user);
    BaseResponse<User> response = new BaseResponse<User>(createdUser, "Created user successfully");
    return ResponseEntity.ok(response);
  }

  @PutMapping("/{id}")
  public ResponseEntity<BaseResponse<User>> updateUser(@PathVariable Integer id, @RequestBody UpdateUserRequest updateUserRequest){
    User updatedUser = userService.update(id, updateUserRequest);
    BaseResponse<User> response = new BaseResponse<User>(updatedUser, "Updated user successfully");
    return ResponseEntity.ok(response);
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<BaseResponse<Boolean>> deleteUser(@PathVariable Integer id){
    Boolean data = userService.delete(id);
    BaseResponse<Boolean> response = new BaseResponse<Boolean>(data, "Deleted user successfully");
    return ResponseEntity.ok(response);
  }

  @PostMapping("/search")
  public ResponseEntity<BaseResponse<Page<User>>> search(UserFilter userFilter, Pageable pageable){
    Page<User> data = userService.search(userFilter, pageable);
    BaseResponse<Page<User>> response = new BaseResponse<Page<User>>(data, "Search users successfully");
    return ResponseEntity.ok(response);
  }

  @PostMapping("/search-v2")
  public ResponseEntity<BaseResponse<Page<User>>> searchv2(UserFilterV2 userFilter, Pageable pageable){
    Page<User> data = userService.searchv2(userFilter, pageable);
    BaseResponse<Page<User>> response = new BaseResponse<Page<User>>(data, "Search users successfully");
    return ResponseEntity.ok(response);
  }
}
