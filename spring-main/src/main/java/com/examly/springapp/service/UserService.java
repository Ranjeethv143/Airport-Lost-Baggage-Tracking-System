package com.examly.springapp.service;

import java.util.List;

import org.springframework.data.domain.Page;

import com.examly.springapp.model.User;

public interface UserService {
    User saveUser(User user);
   List<User> getAllUser();
    User getUserById(Long id);
    User updateUser(Long id,User updatedUser);
    Page<User> paginationAndSorting(int pageSize,int pageNumber);
    List<User> getUsersByRole(String role);
    User getUserByEmail(String email);
}

