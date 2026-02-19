package org.example.user_management_2.controller;

import java.util.List;

import org.example.user_management_2.dto.*;
import org.example.user_management_2.entity.*;
import org.example.user_management_2.service.*;
import org.springframework.web.bind.annotation.*;
import org.example.user_management_2.common.BaseResponse;
import org.example.user_management_2.repository.UserRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/departments")
public class DepartmentController {
  private final IDepartmentService departmentService;
  private final IUserService userService;

  @PostMapping("/search")
  public ResponseEntity<BaseResponse<Page<Department>>> search(@RequestBody DepartmentFilter departmentFilter, Pageable pageable) {
    Page<Department> data = departmentService.search(departmentFilter, pageable);
    BaseResponse<Page<Department>> response = new BaseResponse<Page<Department>>(data,
        "Retrieved department information successfully");
    return ResponseEntity.ok(response);
  }

  @PostMapping
  public ResponseEntity<BaseResponse<Department>> create(@RequestBody CreateDepartmentRequest department) {
    Department createdDepartment = departmentService.create(department);
    BaseResponse<Department> response = new BaseResponse<Department>(createdDepartment,
        "Created department successfully");
    return ResponseEntity.ok(response);
  }

  @PutMapping("/{id}")
  public ResponseEntity<BaseResponse<Department>> update(@PathVariable Integer id,
      @RequestBody UpdateDepartmentRequest updateDepartmentRequest) {
    Department data = departmentService.update(id, updateDepartmentRequest);
    BaseResponse<Department> response = new BaseResponse<Department>(data, "updated department successfully");
    return ResponseEntity.ok(response);
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<BaseResponse<Boolean>> delete(@PathVariable Integer id) {
    Boolean data = departmentService.delete(id);
    BaseResponse<Boolean> response = new BaseResponse<Boolean>(data, "deleted department successfully");
    return ResponseEntity.ok(response);
  }

  @PostMapping("/{id}/addMember")
  public ResponseEntity<BaseResponse<Department>> addMember(@RequestBody Integer departmentId,
      @RequestBody List<Integer> memberIds) {
    List<User> members = userService.findAllById(memberIds);
    Department department = departmentService.findById(departmentId);
    for (User member : members) {
      member.setDepartment(department);
    }
    BaseResponse<Department> response = new BaseResponse<Department>(department,
        "add members to department successfully");
    return ResponseEntity.ok(response);
  }
}
