package org.example.user_management_2.dto;

import org.example.user_management_2.entity.Department;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class CreateUserRequest{
  @NotNull(message = "username cannot be null")
  private String username;
  @NotNull(message = "password cannot be null")
  private String password;
  @NotNull(message = "firstName cannot be null")
  private String firstName;
  @NotNull(message = "lastName cannot be null")
  private String lastName;
  @NotBlank(message = "role cannot be blank")
  private String role;
  private Integer departmentId;
}
