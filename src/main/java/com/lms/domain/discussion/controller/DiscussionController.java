package com.lms.domain.discussion.controller;

import com.lms.common.dto.ApiResponse;
import com.lms.domain.discussion.dto.CreateDiscussionReplyRequest;
import com.lms.domain.discussion.dto.CreateDiscussionRequest;
import com.lms.domain.discussion.dto.DiscussionDto;
import com.lms.domain.discussion.dto.DiscussionReplyDto;
import com.lms.domain.discussion.service.DiscussionReplyService;
import com.lms.domain.discussion.service.DiscussionService;
import com.lms.security.CustomUserDetails;
import com.lms.security.Roles;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/discussions")
@RequiredArgsConstructor
@PreAuthorize(Roles.AUTHENTICATED)
public class DiscussionController {

    private final DiscussionService discussionService;
    private final DiscussionReplyService discussionReplyService;

    @GetMapping
    public ApiResponse<List<DiscussionDto>> getAllDiscussions() {
        return ApiResponse.success(discussionService.getAllDiscussions());
    }

    @PostMapping
    public ApiResponse<DiscussionDto> createDiscussion(@Valid @RequestBody CreateDiscussionRequest request, @AuthenticationPrincipal CustomUserDetails userDetails) {
        return ApiResponse.success(discussionService.createDiscussion(request, userDetails.getUser().getId()));
    }

    @GetMapping("/{id}")
    public ApiResponse<DiscussionDto> getDiscussionById(@PathVariable Integer id) {
        return ApiResponse.success(discussionService.getDiscussionById(id));
    }

    @GetMapping("/course/{courseId}")
    public ApiResponse<List<DiscussionDto>> getDiscussionsByCourseId(@PathVariable Integer courseId) {
        return ApiResponse.success(discussionService.getDiscussionsByCourseId(courseId));
    }

    @PutMapping("/{id}")
    @PreAuthorize(Roles.ADMIN_OR_TEACHER)
    public ApiResponse<DiscussionDto> updateDiscussion(@PathVariable Integer id, @Valid @RequestBody CreateDiscussionRequest request) {
        return ApiResponse.success(discussionService.updateDiscussion(id, request));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize(Roles.ADMIN_OR_TEACHER)
    public ApiResponse<Void> deleteDiscussion(@PathVariable Integer id) {
        discussionService.deleteDiscussion(id);
        return ApiResponse.success(null);
    }

    // New endpoint for creating replies
    @PostMapping("/{id}/replies")
    public ApiResponse<DiscussionReplyDto> createReply(
            @PathVariable Integer id,
            @Valid @RequestBody CreateDiscussionReplyRequest request,
            @AuthenticationPrincipal CustomUserDetails userDetails) {
        return ApiResponse.success(discussionReplyService.createDiscussionReply(id, request, userDetails.getUser()));
    }
}
