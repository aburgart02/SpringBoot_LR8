package com.lr8.lr8.service;

import com.lr8.lr8.dto.UserDto;
import com.lr8.lr8.entity.User;

import java.util.List;

public interface UserService {

    void saveUser(UserDto userDto);

    User findUserByEmail(String email);

    List<UserDto> findAllUsers();

}