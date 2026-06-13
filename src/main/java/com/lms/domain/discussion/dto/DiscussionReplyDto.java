package com.lms.domain.discussion.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DiscussionReplyDto {
    private Integer id;
    private Integer discussionId;
    private Integer authorId;
    private String authorName;
    private String authorRole;
    private String content;
    private LocalDateTime createdAt;
    private String time;
    @Builder.Default
    private Integer likesCount = 0;
}
