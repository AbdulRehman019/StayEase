package com.abd.stayease.service;

import com.abd.stayease.dto.AuthRequest;
import com.abd.stayease.dto.UserRequest;
import com.abd.stayease.dto.UserResponse;

import java.util.List;

public interface IUserService {
    UserResponse findById(Long id);
    List<UserResponse> findAllUsers();
    UserResponse updateById(Long id, UserRequest userRequest);
    UserResponse createUser(AuthRequest authRequest);
    void deleteUser(Long id);
}
