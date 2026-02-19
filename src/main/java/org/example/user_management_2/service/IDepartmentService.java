package org.example.user_management_2.service;

import java.util.List;

import org.example.user_management_2.dto.CreateDepartmentRequest;
import org.example.user_management_2.dto.DepartmentFilter;
import org.example.user_management_2.dto.UpdateDepartmentRequest;
import org.example.user_management_2.entity.Department;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface IDepartmentService{
  Department create(CreateDepartmentRequest department);
  Department update(Integer id, UpdateDepartmentRequest updateDepartmentRequest);
  Boolean delete(Integer id);
  Page<Department> search(DepartmentFilter departmentFilter, Pageable pageable);
  Department findById(Integer id);
}
