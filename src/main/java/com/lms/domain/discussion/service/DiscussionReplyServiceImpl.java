package com.lms.domain.discussion.service;

import com.lms.common.exception.ResourceNotFoundException;
import com.lms.domain.discussion.dto.CreateDiscussionReplyRequest;
import com.lms.domain.discussion.dto.DiscussionReplyDto;
import com.lms.domain.discussion.entity.Discussion;
import com.lms.domain.discussion.entity.DiscussionReply;
import com.lms.domain.discussion.repository.DiscussionReplyRepository;
import com.lms.domain.discussion.repository.DiscussionRepository;
import com.lms.domain.user.entity.User;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class DiscussionReplyServiceImpl implements DiscussionReplyService {

    private final DiscussionReplyRepository discussionReplyRepository;
    private final DiscussionRepository discussionRepository;
    private final ModelMapper modelMapper;

    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    @Override
    @Transactional
    public DiscussionReplyDto createDiscussionReply(Integer discussionId, CreateDiscussionReplyRequest request, User author) {
        Discussion discussion = discussionRepository.findById(discussionId)
                .orElseThrow(() -> new ResourceNotFoundException("Discussion not found"));

        DiscussionReply reply = new DiscussionReply();
        reply.setDiscussion(discussion);
        reply.setAuthor(author);
        reply.setContent(request.getContent());

        reply = discussionReplyRepository.save(reply);
        return toDto(reply);
    }

    @Override
    public DiscussionReplyDto getDiscussionReplyById(Integer id) {
        DiscussionReply reply = discussionReplyRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Discussion reply not found"));
        return toDto(reply);
    }

    @Override
    public List<DiscussionReplyDto> getDiscussionRepliesByDiscussionId(Integer discussionId) {
        return discussionReplyRepository.findByDiscussionId(discussionId).stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public void deleteDiscussionReply(Integer id) {
        if (!discussionReplyRepository.existsById(id)) {
            throw new ResourceNotFoundException("Discussion reply not found");
        }
        discussionReplyRepository.deleteById(id);
    }

    private DiscussionReplyDto toDto(DiscussionReply reply) {
        DiscussionReplyDto dto = modelMapper.map(reply, DiscussionReplyDto.class);
        dto.setDiscussionId(reply.getDiscussion().getId());
        dto.setAuthorId(reply.getAuthor().getId());
        dto.setAuthorName(reply.getAuthor().getName());
        dto.setAuthorRole(reply.getAuthor().getRole());
        
        // Format time for frontend
        if (reply.getCreatedAt() != null) {
            dto.setTime(reply.getCreatedAt().format(DATE_FORMATTER));
        }
        
        return dto;
    }
}
