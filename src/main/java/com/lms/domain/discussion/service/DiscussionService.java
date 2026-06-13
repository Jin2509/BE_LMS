package com.lms.domain.discussion.service;

import com.lms.domain.discussion.dto.CreateDiscussionRequest;
import com.lms.domain.discussion.dto.DiscussionDto;

import java.util.List;

public interface DiscussionService {
    DiscussionDto createDiscussion(CreateDiscussionRequest request, Integer authorId);
    DiscussionDto getDiscussionById(Integer id);
    List<DiscussionDto> getAllDiscussions();
    List<DiscussionDto> getDiscussionsByCourseId(Integer courseId);
    DiscussionDto updateDiscussion(Integer id, CreateDiscussionRequest request);
    void deleteDiscussion(Integer id);
}
