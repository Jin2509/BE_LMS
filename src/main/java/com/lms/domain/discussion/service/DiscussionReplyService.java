package com.lms.domain.discussion.service;

import com.lms.domain.discussion.dto.CreateDiscussionReplyRequest;
import com.lms.domain.discussion.dto.DiscussionReplyDto;
import com.lms.domain.user.entity.User;

import java.util.List;

public interface DiscussionReplyService {
    DiscussionReplyDto createDiscussionReply(Integer discussionId, CreateDiscussionReplyRequest request, User author);
    DiscussionReplyDto getDiscussionReplyById(Integer id);
    List<DiscussionReplyDto> getDiscussionRepliesByDiscussionId(Integer discussionId);
    void deleteDiscussionReply(Integer id);
}
