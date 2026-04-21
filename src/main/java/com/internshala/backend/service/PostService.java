package com.internshala.backend.service;

import com.internshala.backend.entity.Post;
import com.internshala.backend.repository.PostRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class PostService {

    @Autowired
    private PostRepository postRepository;

    @Autowired
    private ViralityService viralityService;

    
    public void createPost(Post post) {
        post.setCreatedAt(LocalDateTime.now());
        postRepository.save(post);
    }

   
    public void likePost(Long postId) {
        viralityService.updateScore(postId, "LIKE");
    }
}