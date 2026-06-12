package com.lms.domain.discussion.service;

import com.lms.domain.discussion.dto.CreateDiscussionReplyRequest;
import com.lms.domain.discussion.dto.DiscussionReplyDto;

import java.util.List;

public interface DiscussionReplyService {
    DiscussionReplyDto createDiscussionReply(CreateDiscussionReplyRequest request, Long authorId);
    DiscussionReplyDto getDiscussionReplyById(Long id);
    List<DiscussionReplyDto> getDiscussionRepliesByDiscussionId(Long discussionId);
    void deleteDiscussionReply(Long id);
}
