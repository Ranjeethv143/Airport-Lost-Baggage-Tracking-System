package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.model.Comment;
import com.examly.springapp.service.CommentService;

@RestController
@RequestMapping("/api/comments")
public class CommentController {
    @Autowired
    private CommentService commentRepo;
    @PostMapping
    public ResponseEntity<Comment> addComment(@RequestBody Comment comment){
        Comment newComment=commentRepo.addComment(comment);
        return ResponseEntity.status(HttpStatus.CREATED).body(newComment);
    }
    @GetMapping
    public List<Comment> getAllComments(){
        return commentRepo.getAllComments();
    }
    @GetMapping("/{id}")
    public ResponseEntity<Comment> getCommentById(@PathVariable long id){
        Comment nComment=commentRepo.getCommentById(id);
        return ResponseEntity.ok(nComment);
    }
}
