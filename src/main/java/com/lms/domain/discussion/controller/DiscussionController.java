package com.lms.domain.discussion.controller;

import com.lms.common.dto.ApiResponse;
import com.lms.domain.discussion.dto.CreateDiscussionRequest;
import com.lms.domain.discussion.dto.DiscussionDto;
import com.lms.domain.discussion.service.DiscussionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/discussions")
@RequiredArgsConstructor
public class DiscussionController {

    private final DiscussionService discussionService;

    @PostMapping
    public ApiResponse<DiscussionDto> createDiscussion(@Valid @RequestBody CreateDiscussionRequest request, @RequestParam Integer authorId) {
        return ApiResponse.success(discussionService.createDiscussion(request, authorId));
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
    public ApiResponse<DiscussionDto> updateDiscussion(@PathVariable Integer id, @Valid @RequestBody CreateDiscussionRequest request) {
        return ApiResponse.success(discussionService.updateDiscussion(id, request));
    }

    @DeleteMapping("/{id}")
    public ApiResponse<Void> deleteDiscussion(@PathVariable Integer id) {
        discussionService.deleteDiscussion(id);
        return ApiResponse.success(null);
    }
}
