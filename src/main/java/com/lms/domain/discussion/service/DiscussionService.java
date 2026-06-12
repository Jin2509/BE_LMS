package com.lms.domain.discussion.service;

import com.lms.domain.discussion.dto.CreateDiscussionRequest;
import com.lms.domain.discussion.dto.DiscussionDto;

import java.util.List;

public interface DiscussionService {
    DiscussionDto createDiscussion(CreateDiscussionRequest request, Long authorId);
    DiscussionDto getDiscussionById(Long id);
    List<DiscussionDto> getDiscussionsByCourseId(Long courseId);
    DiscussionDto updateDiscussion(Long id, CreateDiscussionRequest request);
    void deleteDiscussion(Long id);
}
