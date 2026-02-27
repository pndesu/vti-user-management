package org.example.user_management_2.controller;

import java.util.List;

import org.example.user_management_2.dto.*;
import org.example.user_management_2.entity.*;
import org.example.user_management_2.service.*;
import org.springframework.web.bind.annotation.*;

import jakarta.transaction.Transactional;
import jakarta.validation.Valid;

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
  public ResponseEntity<BaseResponse<Department>> create(@Valid @RequestBody CreateDepartmentRequest department) {
    Department createdDepartment = departmentService.create(department);
    BaseResponse<Department> response = new BaseResponse<Department>(createdDepartment,
        "Created department successfully");
    return ResponseEntity.ok(response);
  }

  @PutMapping("/{id}")
  public ResponseEntity<BaseResponse<Department>> update(@PathVariable Integer id,
      @Valid @RequestBody UpdateDepartmentRequest updateDepartmentRequest) {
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

  // TODO không được phép để @Transaction ở controller, thường chỉ để ở service, một số TH đb có thể để ở repo
  // TODO refactor lại nhé, controller thường chỉ dùng để điều phối request, có nghĩa là code ở controller rất ít,
  //  hạn chế xử lý logic ở đây, logic nên đc quyết định bởi bussiness. em có thể inject service A vào service B được.
  @PostMapping("/{id}/change-member")
  @Transactional
  public ResponseEntity<BaseResponse<Department>> changeMember(@RequestBody AssignUserRequest request) {
    List<User> chosenMembers = userService.findAllById(request.getChosenIds());
    List<User> notChosenMembers = userService.findAllById(request.getNotChosenIds());
    Department department = departmentService.findById(request.getDepartmentId());
    for (User chosenMember : chosenMembers) {
      chosenMember.setDepartment(department);
    }
    for (User notChosenMember : notChosenMembers) {
      notChosenMember.setDepartment(null);
    }
    BaseResponse<Department> response = new BaseResponse<Department>(department,
        "adjust members successfully");
    return ResponseEntity.ok(response);
  }
}
