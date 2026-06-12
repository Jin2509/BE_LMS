package com.lms.domain.discussion.repository;

import com.lms.domain.discussion.entity.DiscussionLike;
import com.lms.domain.discussion.entity.DiscussionLikeId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DiscussionLikeRepository extends JpaRepository<DiscussionLike, DiscussionLikeId> {
}
