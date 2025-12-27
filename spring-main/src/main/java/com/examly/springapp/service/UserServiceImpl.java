package com.examly.springapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.User;
import com.examly.springapp.repository.UserRepo;

@Service
public class UserServiceImpl implements UserService{
  @Autowired
  UserRepo userRepo;

    @Override
  public User saveUser(User user){
    return userRepo.save(user);
  }
  @Override
  public List<User> getAllUser(){
    return userRepo.findAll();
  }
  @Override
  public User getUserById(Long id){
    return userRepo.findById(id).orElseThrow();
  }

  @Override
  public User updateUser(Long id,User updatedUser){
    User existingUser=userRepo.findById(id).orElseThrow();
    existingUser.setUsername(updatedUser.getUsername());
    existingUser.setEmail(updatedUser.getEmail());
    existingUser.setFullName(updatedUser.getFullName());
    existingUser.setRole(updatedUser.getRole());
    return userRepo.save(existingUser);
  }
  @Override
  public Page<User> paginationAndSorting(int pageSize, int pageNumber) {
    if(pageNumber<0){
        pageNumber=5;
    }
    if(pageSize<0){
        pageSize=10;
    }
    Sort sort=Sort.by("userId").ascending();
    Pageable pageable=PageRequest.of(pageSize, pageNumber,sort);
    return userRepo.findAll(pageable);
  }
  @Override
  public List<User> getUsersByRole(String role){
    return userRepo.findByRole(role);
  }
  @Override
  public User getUserByEmail(String email){
    return userRepo.findByEmail(email);
  }
}


