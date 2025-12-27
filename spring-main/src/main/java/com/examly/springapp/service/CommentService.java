package com.examly.springapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Comment;
import com.examly.springapp.repository.CommentRepo;

@Service
public class CommentService {
    @Autowired
    private CommentRepo commentRepo;
    public Comment addComment(Comment comment){
        return commentRepo.save(comment);
    }
    public List<Comment> getAllComments(){
        return commentRepo.findAll();
    }
    public Comment getCommentById(long id){
        return commentRepo.findById(id).orElseThrow();
    }
}
