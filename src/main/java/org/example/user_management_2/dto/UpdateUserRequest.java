package org.example.user_management_2.dto;

import org.example.user_management_2.entity.Department;

import io.micrometer.common.lang.NonNull;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class UpdateUserRequest{
  @NonNull
  private String password;
  @NonNull
  private String firstName;
  @NonNull
  private String lastName;
  @NotBlank
  private String role;
  private Integer departmentId;
}
