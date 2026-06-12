package com.lms.domain.discussion.service;

import com.lms.common.exception.ResourceNotFoundException;
import com.lms.domain.discussion.dto.CreateDiscussionReplyRequest;
import com.lms.domain.discussion.dto.DiscussionReplyDto;
import com.lms.domain.discussion.entity.Discussion;
import com.lms.domain.discussion.entity.DiscussionReply;
import com.lms.domain.discussion.repository.DiscussionReplyRepository;
import com.lms.domain.discussion.repository.DiscussionRepository;
import com.lms.domain.user.entity.User;
import com.lms.domain.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class DiscussionReplyServiceImpl implements DiscussionReplyService {

    private final DiscussionReplyRepository discussionReplyRepository;
    private final DiscussionRepository discussionRepository;
    private final UserRepository userRepository;
    private final ModelMapper modelMapper;

    @Override
    @Transactional
    public DiscussionReplyDto createDiscussionReply(CreateDiscussionReplyRequest request, Integer authorId) {
        Discussion discussion = discussionRepository.findById(request.getDiscussionId())
                .orElseThrow(() -> new ResourceNotFoundException("Discussion not found"));

        User author = userRepository.findById(authorId)
                .orElseThrow(() -> new ResourceNotFoundException("Author not found"));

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
        return dto;
    }
}
