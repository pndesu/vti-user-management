package org.example.user_management_2.service.impl;

import java.util.List;
import java.util.Optional;

import org.example.user_management_2.dto.*;
import org.example.user_management_2.entity.*;
import org.example.user_management_2.exception.BusinessException;
import org.example.user_management_2.mapper.UserMapper;
import org.example.user_management_2.repository.*;
import org.example.user_management_2.service.IUserService;
import org.example.user_management_2.specification.UserSpecification;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class UserService implements IUserService {

  private final UserRepository userRepository;
  private final DepartmentRepository departmentRepository;
  private final UserMapper userMapper;

  @Override
  public User getById(Integer id) {
    return userRepository.findById(id)
        .orElseThrow(() -> new BusinessException("User not found"));
  }

  @Override
  public Page<User> getByFirstName(String firstName, Pageable pageable) {
    return userRepository.findByFirstNameContainingIgnoreCase(firstName, pageable);
  }

  @Override
  public Page<User> getByLastName(String lastName, Pageable pageable) {
    return userRepository.findByLastNameContainingIgnoreCase(lastName, pageable);
  }

  @Override
  public Page<User> getByName(String firstName, String lastName, Pageable pageable) {
    Specification<User> spec = Specification.where(null);

    if (firstName != null) {
      spec = spec.and(UserSpecification.firstNameLike(firstName));
    }

    if (lastName != null) {
      spec = spec.and(UserSpecification.lastNameLike(lastName));
    }

    return userRepository.findAll(spec, pageable);
  }

  @Override
  @Transactional
  public User create(CreateUserRequest request) {
    User existedUser = userRepository.findByUsername(request.getUsername());
    if (existedUser != null) {
      throw new BusinessException("username already existed");
    }
    User createdUser = userMapper.fromCreate(request);
    if (request.getDepartmentId() != null) {
      Optional<Department> department = departmentRepository.findById(request.getDepartmentId());
      if (department.isEmpty()) { // department == null
        throw new BusinessException("department not found");
      }
      createdUser.setDepartment(department.get());
    }
    return userRepository.save(createdUser);
  }

  @Override
  @Transactional
  public User update(Integer id, UpdateUserRequest request) {
    User existedUser = userRepository.findById(id).orElseThrow(() -> new BusinessException("User not found"));
    existedUser = userMapper.fromUpdate(request);
    Department department = departmentRepository.findById(request.getDepartmentId())
        .orElseThrow(() -> new BusinessException("Department not found"));
    existedUser.setDepartment(department);
    return userRepository.save(existedUser);
  }

  @Override
  @Transactional
  public Boolean delete(Integer id) {
    userRepository.findById(id).orElseThrow(() -> new BusinessException("User not found"));
    userRepository.deleteById(id);
    return true;
  }

  @Override
  public Page<User> search(UserFilter userFilter, Pageable pageable) {
    log.info("User filter received: {}", userFilter);
    Specification<User> spec = Specification.where(null);

    if (userFilter.getIds() != null) {
      spec = spec.and(UserSpecification.idIn(userFilter.getIds()));
    }

    if (userFilter.getDepartmentIds() != null) {
      spec = spec.and(UserSpecification.departmentIdIn(userFilter.getDepartmentIds()));
    }

    if (userFilter.getFirstName() != null) {
      spec = spec.and(UserSpecification.firstNameLike(userFilter.getFirstName()));
    }

    if (userFilter.getLastName() != null) {
      spec = spec.and(UserSpecification.lastNameLike(userFilter.getLastName()));
    }

    if (userFilter.getRole() != null) {
      spec = spec.and(UserSpecification.roleEquals(userFilter.getRole()));
    }

    return userRepository.findAll(spec, pageable);
  }

  @Override
  public Page<User> searchv2(UserFilterV2 userFilter, Pageable pageable) {
    Specification<User> spec = Specification.where(null);

    if (userFilter.getDepartmentId() != null) {
      spec = spec.and(UserSpecification.departmentIdEquals(userFilter.getDepartmentId()));
    }

    if (userFilter.getRole() != null) {
      spec = spec.and(UserSpecification.roleEquals(userFilter.getRole()));
    }

    if (userFilter.getName() != null) {
      spec = spec.and(UserSpecification.nameLike(userFilter.getName()));
    }

    return userRepository.findAll(spec, pageable);
  }

  @Override
  public List<User> findAllById(List<Integer> ids) {
    return userRepository.findAllById(ids);
  }

  @Override
  public Page<User> getUsers(Pageable pageable) {
    return userRepository.findAll(pageable);
  }
}
