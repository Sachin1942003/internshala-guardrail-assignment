package com.internshala.backend.controller;

import com.internshala.backend.entity.Post;
import com.internshala.backend.entity.Comment;
import com.internshala.backend.service.PostService;
import com.internshala.backend.service.CommentService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/posts")
public class PostController {

    @Autowired
    private PostService postService;

    @Autowired
    private CommentService commentService;

    
    @PostMapping
    public String createPost(@RequestBody Post post) {
        postService.createPost(post);
        return "Post created successfully";
    }

    
    @PostMapping("/{postId}/comments")
    public String addComment(@PathVariable Long postId,
                             @RequestBody Comment comment,
                             @RequestParam(defaultValue = "false") boolean isBot,
                             @RequestParam(required = false) Long userId) {

        commentService.addComment(postId, comment, isBot, userId);
        return "Comment added successfully";
    }
    @PostMapping("/{postId}/like")
    public String likePost(@PathVariable Long postId) {
        postService.likePost(postId);
        return "Post liked successfully";
    }
    @ExceptionHandler(IllegalArgumentException.class)
    @ResponseStatus(org.springframework.http.HttpStatus.TOO_MANY_REQUESTS)
    public String handleException(IllegalArgumentException ex) {
        return ex.getMessage();
    }
}