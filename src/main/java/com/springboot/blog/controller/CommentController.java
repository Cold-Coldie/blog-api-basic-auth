package com.springboot.blog.controller;

import com.springboot.blog.entity.Comment;
import com.springboot.blog.payload.CommentDto;
import com.springboot.blog.service.CommentService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class CommentController {
    private final CommentService commentService;

    @Autowired
    public CommentController(CommentService commentService) {
        this.commentService = commentService;
    }

    @PostMapping("/posts/{post-id}/comments")
    public ResponseEntity<CommentDto> createComment(@PathVariable("post-id") long postId, @Valid @RequestBody CommentDto commentDto) {
        return new ResponseEntity<>(commentService.createComment(postId, commentDto), HttpStatus.CREATED);
    }

    @GetMapping("/posts/{post-id}/comments")
    public ResponseEntity<List<CommentDto>> getCommentsByPostId(@PathVariable("post-id") long postId) {
        return ResponseEntity.ok(commentService.getCommentsByPostId(postId));
    }

    @GetMapping("/posts/{post-id}/comments/{comment-id}")
    public ResponseEntity<CommentDto> getCommentById(@PathVariable("post-id") long postId, @PathVariable("comment-id") long commentId) {
        return ResponseEntity.ok(commentService.getCommentById(postId, commentId));
    }

    @PutMapping("/posts/{post-id}/comments/{comment-id}")
    public ResponseEntity<CommentDto> updateComment(@PathVariable("post-id") long postId, @PathVariable("comment-id") long commentId, @Valid @RequestBody CommentDto commentDto) {
        return ResponseEntity.ok(commentService.updateComment(postId, commentId, commentDto));
    }

    @DeleteMapping("/posts/{post-id}/comments/{comment-id}")
    public ResponseEntity<String> deleteComment(@PathVariable("post-id") long postId, @PathVariable("comment-id") long commentId) {
        commentService.deleteComment(postId, commentId);
        return ResponseEntity.ok(String.format("Comment with id : %s has been deleted successfully", commentId));
    }
}
