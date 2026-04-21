package com.internshala.backend.service;

import com.internshala.backend.entity.Comment;
import com.internshala.backend.repository.CommentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class CommentService {

    @Autowired
    private CommentRepository commentRepository;

    @Autowired
    private GuardrailService guardrailService;

    @Autowired
    private ViralityService viralityService;
    
    @Autowired
    private NotificationService notificationService;

    public void addComment(Long postId, Comment comment, boolean isBot, Long userId) {

        
        if (comment.getDepthLevel() > 20) {
            throw new IllegalArgumentException("Depth limit exceeded (max 20)");
        }

        
        if (isBot) {

           
            if (!guardrailService.canBotComment(postId)) {
                throw new IllegalArgumentException("Bot limit reached (100)");
            }

            
            if (!guardrailService.checkCooldown(comment.getAuthorId(), userId)) {
                throw new IllegalArgumentException("Cooldown active: try after 10 minutes");
            }
        }

        
        comment.setPostId(postId);
        comment.setCreatedAt(java.time.LocalDateTime.now());
        commentRepository.save(comment);
        
        if (isBot) {
            notificationService.notifyUser(userId,
                "Bot " + comment.getAuthorId() + " replied to your post");
        }

        // Virality
        if (isBot)
            viralityService.updateScore(postId, "BOT");
        else
            viralityService.updateScore(postId, "COMMENT");
    }
}