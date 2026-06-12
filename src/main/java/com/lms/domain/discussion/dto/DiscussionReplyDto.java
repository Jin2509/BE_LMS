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
    private Long id;
    private Long discussionId;
    private Long authorId;
    private String content;
    private LocalDateTime createdAt;
}
