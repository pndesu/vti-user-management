package org.example.user_management_2.dto;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class AssignUserRequest{
  private Integer departmentId;
  private List<Integer> chosenIds;
  private List<Integer> notChosenIds;
}
