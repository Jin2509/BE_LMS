package com.lms.domain.discussion.repository;

import com.lms.domain.discussion.entity.DiscussionReply;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DiscussionReplyRepository extends JpaRepository<DiscussionReply, Integer> {
    List<DiscussionReply> findByDiscussionId(Integer discussionId);
}
