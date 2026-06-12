package com.lms.domain.discussion.service;

import com.lms.domain.discussion.dto.CreateDiscussionReplyRequest;
import com.lms.domain.discussion.dto.DiscussionReplyDto;

import java.util.List;

public interface DiscussionReplyService {
    DiscussionReplyDto createDiscussionReply(CreateDiscussionReplyRequest request, Integer authorId);
    DiscussionReplyDto getDiscussionReplyById(Integer id);
    List<DiscussionReplyDto> getDiscussionRepliesByDiscussionId(Integer discussionId);
    void deleteDiscussionReply(Integer id);
}
