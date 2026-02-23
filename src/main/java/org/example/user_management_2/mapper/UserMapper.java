package org.example.user_management_2.mapper;

import org.example.user_management_2.dto.CreateUserRequest;
import org.example.user_management_2.dto.UpdateUserRequest;
import org.example.user_management_2.entity.User;
import org.mapstruct.Mapper;
import org.springframework.stereotype.Component;

@Mapper(componentModel = "spring")
public interface UserMapper{
  User fromCreate(CreateUserRequest request);
  User fromUpdate(UpdateUserRequest request);
}
