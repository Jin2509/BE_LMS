package com.lms.domain.discussion.service;

import com.lms.common.exception.ResourceNotFoundException;
import com.lms.domain.course.entity.Course;
import com.lms.domain.course.repository.CourseRepository;
import com.lms.domain.discussion.dto.CreateDiscussionRequest;
import com.lms.domain.discussion.dto.DiscussionDto;
import com.lms.domain.discussion.dto.DiscussionReplyDto;
import com.lms.domain.discussion.entity.Discussion;
import com.lms.domain.discussion.repository.DiscussionRepository;
import com.lms.domain.user.entity.User;
import com.lms.domain.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class DiscussionServiceImpl implements DiscussionService {

    private final DiscussionRepository discussionRepository;
    private final CourseRepository courseRepository;
    private final UserRepository userRepository;
    private final DiscussionReplyService discussionReplyService;
    private final ModelMapper modelMapper;

    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    @Override
    @Transactional
    public DiscussionDto createDiscussion(CreateDiscussionRequest request, Integer authorId) {
        Course course = courseRepository.findById(request.getCourseId())
                .orElseThrow(() -> new ResourceNotFoundException("Course not found"));

        User author = userRepository.findById(authorId)
                .orElseThrow(() -> new ResourceNotFoundException("Author not found"));

        Discussion discussion = new Discussion();
        discussion.setCourse(course);
        discussion.setAuthor(author);
        discussion.setTitle(request.getTitle());
        discussion.setContent(request.getContent());

        discussion = discussionRepository.save(discussion);
        return toDto(discussion);
    }

    @Override
    public DiscussionDto getDiscussionById(Integer id) {
        Discussion discussion = discussionRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Discussion not found"));
        return toDto(discussion, true);
    }

    @Override
    public List<DiscussionDto> getAllDiscussions() {
        return discussionRepository.findAll().stream()
                .map(d -> toDto(d, false))
                .collect(Collectors.toList());
    }

    @Override
    public List<DiscussionDto> getDiscussionsByCourseId(Integer courseId) {
        return discussionRepository.findByCourseId(courseId).stream()
                .map(d -> toDto(d, false))
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public DiscussionDto updateDiscussion(Integer id, CreateDiscussionRequest request) {
        Discussion discussion = discussionRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Discussion not found"));

        if (!discussion.getCourse().getId().equals(request.getCourseId())) {
            Course newCourse = courseRepository.findById(request.getCourseId())
                    .orElseThrow(() -> new ResourceNotFoundException("Course not found"));
            discussion.setCourse(newCourse);
        }

        discussion.setTitle(request.getTitle());
        discussion.setContent(request.getContent());

        discussion = discussionRepository.save(discussion);
        return toDto(discussion);
    }

    @Override
    @Transactional
    public void deleteDiscussion(Integer id) {
        if (!discussionRepository.existsById(id)) {
            throw new ResourceNotFoundException("Discussion not found");
        }
        discussionRepository.deleteById(id);
    }

    private DiscussionDto toDto(Discussion discussion) {
        return toDto(discussion, false);
    }

    private DiscussionDto toDto(Discussion discussion, boolean includeReplies) {
        DiscussionDto dto = modelMapper.map(discussion, DiscussionDto.class);
        dto.setCourseId(discussion.getCourse().getId());
        dto.setCourseName(discussion.getCourse().getName());
        dto.setAuthorId(discussion.getAuthor().getId());
        dto.setAuthorName(discussion.getAuthor().getName());
        
        // Format time for frontend
        if (discussion.getCreatedAt() != null) {
            dto.setTime(discussion.getCreatedAt().format(DATE_FORMATTER));
        }
        
        // Get replies count
        List<DiscussionReplyDto> replies = discussionReplyService.getDiscussionRepliesByDiscussionId(discussion.getId());
        dto.setRepliesCount(replies.size());
        
        if (includeReplies) {
            dto.setReplies(replies);
        }
        
        return dto;
    }
}
