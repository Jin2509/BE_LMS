package com.lms.domain.discussion.controller;

import com.lms.common.dto.ApiResponse;
import com.lms.domain.discussion.dto.CreateDiscussionReplyRequest;
import com.lms.domain.discussion.dto.DiscussionReplyDto;
import com.lms.domain.discussion.service.DiscussionReplyService;
import com.lms.security.CustomUserDetails;
import com.lms.security.Roles;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController 
@RequestMapping("/api/discussion-replies")
@RequiredArgsConstructor
@PreAuthorize(Roles.AUTHENTICATED)
public class DiscussionReplyController {

    private final DiscussionReplyService discussionReplyService;

    @PostMapping
    public ApiResponse<DiscussionReplyDto> createDiscussionReply(@Valid @RequestBody CreateDiscussionReplyRequest request, @RequestParam Integer discussionId, @AuthenticationPrincipal CustomUserDetails userDetails) {
        return ApiResponse.success(discussionReplyService.createDiscussionReply(discussionId, request, userDetails.getUser()));
    }

    @GetMapping("/{id}")
    public ApiResponse<DiscussionReplyDto> getDiscussionReplyById(@PathVariable Integer id) {
        return ApiResponse.success(discussionReplyService.getDiscussionReplyById(id));
    }

    @GetMapping("/discussion/{discussionId}")
    public ApiResponse<List<DiscussionReplyDto>> getDiscussionRepliesByDiscussionId(@PathVariable Integer discussionId) {
        return ApiResponse.success(discussionReplyService.getDiscussionRepliesByDiscussionId(discussionId));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize(Roles.ADMIN_OR_TEACHER)
    public ApiResponse<Void> deleteDiscussionReply(@PathVariable Integer id) {
        discussionReplyService.deleteDiscussionReply(id);
        return ApiResponse.success(null);
    }
}
