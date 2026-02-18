package org.example.user_management_2.service;

import java.util.List;

import org.example.user_management_2.dto.CreateDepartmentRequest;
import org.example.user_management_2.dto.DepartmentFilter;
import org.example.user_management_2.dto.UpdateDepartmentRequest;
import org.example.user_management_2.entity.Department;

public interface IDepartmentService{
  Department create(CreateDepartmentRequest department);
  Department update(Integer id, UpdateDepartmentRequest updateDepartmentRequest);
  Boolean delete(Integer id);
  List<Department> search(DepartmentFilter departmentFilter);
  Department findById(Integer id);
}
