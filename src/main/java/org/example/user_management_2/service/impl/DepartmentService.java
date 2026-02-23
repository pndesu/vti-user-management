package org.example.user_management_2.service.impl;

import java.util.List;

import org.example.user_management_2.dto.*;
import org.example.user_management_2.entity.Department;
import org.example.user_management_2.exception.BusinessException;
import org.example.user_management_2.mapper.DepartmentMapper;
import org.example.user_management_2.repository.DepartmentRepository;
import org.example.user_management_2.service.IDepartmentService;
import org.example.user_management_2.specification.DepartmentSpecification;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class DepartmentService implements IDepartmentService {

  private final DepartmentRepository departmentRepository;
  private final DepartmentMapper departmentMapper;

  @Override
  @Transactional
  public Department create(CreateDepartmentRequest request) {
    Department existedDepartment = departmentRepository.findByName(request.getName());
    if (existedDepartment != null) {
      throw new BusinessException("department existed");
    }
    Department createdDepartment = departmentMapper.fromCreate(request);
    return departmentRepository.save(createdDepartment);
  }

  @Override
  @Transactional
  public Department update(Integer id, UpdateDepartmentRequest request) {
    Department existedDepartment = departmentRepository.findById(id)
        .orElseThrow(() -> new BusinessException("Department not found"));
    if (departmentRepository.findByName(request.getName()) != null) {
      throw new BusinessException("Department name already existed");
    }
    existedDepartment = departmentMapper.fromUpdate(request);
    return existedDepartment;
  }

  @Override
  @Transactional
  public Boolean delete(Integer id) {
    departmentRepository.findById(id).orElseThrow(() -> new BusinessException("Department not found"));
    departmentRepository.deleteById(id);
    return true;
  }

  @Override
  public Page<Department> search(DepartmentFilter departmentFilter, Pageable pageable) {
    Specification<Department> spec = Specification.where(null);

    if (departmentFilter.getIds() != null) {
      spec = spec.and(DepartmentSpecification.idIn(departmentFilter.getIds()));
    }
    if (departmentFilter.getName() != null) {
      spec = spec.and(DepartmentSpecification.nameLike(departmentFilter.getName()));
    }
    if (departmentFilter.getCreatedDateFrom() != null) {
      spec = spec.and(DepartmentSpecification.createdDateFrom(departmentFilter.getCreatedDateFrom()));
    }
    if (departmentFilter.getCreatedDateTo() != null) {
      spec = spec.and(DepartmentSpecification.createdDateTo(departmentFilter.getCreatedDateTo()));
    }
    return departmentRepository.findAll(spec, pageable);
  }

  @Override
  public Department findById(Integer id) {
    return departmentRepository.findById(id).orElseThrow(() -> new BusinessException("Department not found"));
  }
}
