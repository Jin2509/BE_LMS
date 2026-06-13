package com.lms.domain.discussion.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DiscussionDto {
    private Integer id;
    private Integer courseId;
    private String courseName;
    private Integer authorId;
    private String authorName;
    private String title;
    private String content;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private List<DiscussionReplyDto> replies;
    @Builder.Default
    private Integer repliesCount = 0;
    @Builder.Default
    private Integer likesCount = 0;
    private String time;
    @Builder.Default
    private boolean unread = false;
}
