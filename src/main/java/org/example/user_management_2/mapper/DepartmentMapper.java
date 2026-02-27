package org.example.user_management_2.mapper;

import org.example.user_management_2.dto.CreateDepartmentRequest;
import org.example.user_management_2.dto.UpdateDepartmentRequest;
import org.example.user_management_2.entity.Department;
import org.mapstruct.Mapper;

// todo thiếu: componentModel = "spring",
@Mapper
public interface DepartmentMapper{
  Department fromCreate(CreateDepartmentRequest request);
  Department fromUpdate(UpdateDepartmentRequest request);
}
