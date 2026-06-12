package com.lms.domain.discussion.entity;

import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Embeddable
@Data
@NoArgsConstructor
@AllArgsConstructor
public class DiscussionLikeId implements Serializable {
    private Integer userId;
    private Integer targetId;
    private String targetType;
}
